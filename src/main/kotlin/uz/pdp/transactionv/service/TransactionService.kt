package uz.pdp.transactionv.service

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import uz.pdp.transactionv.dto.*
import uz.pdp.transactionv.exceptions.InsufficientBalanceException
import uz.pdp.transactionv.exceptions.InsufficientStockException
import uz.pdp.transactionv.exceptions.ResourceNotFoundException
import uz.pdp.transactionv.mapper.TransactionItemMapper
import uz.pdp.transactionv.mapper.TransactionMapper
import uz.pdp.transactionv.model.Transaction
import uz.pdp.transactionv.model.TransactionItem
import uz.pdp.transactionv.repo.ProductRepo
import uz.pdp.transactionv.repo.TransactionItemRepo
import uz.pdp.transactionv.repo.TransactionRepo
import uz.pdp.transactionv.repo.UserRepo
import java.math.BigDecimal

@Service
class TransactionService(
    private val transactionRepo: TransactionRepo,
    private val transactionItemRepo: TransactionItemRepo,
    private val userRepo: UserRepo,
    private val productRepo: ProductRepo,
    private val transactionMapper: TransactionMapper,
    private val transactionItemMapper: TransactionItemMapper
) {

    @Transactional
    fun buy(dto: TransactionCreateDto): TransactionResponseDto {
        val user = userRepo.findByIdOrNull(dto.userId)
            ?: throw ResourceNotFoundException("User not found")

        var totalAmount = BigDecimal.ZERO
        val transactionItems = mutableListOf<TransactionItem>()

        val transaction = Transaction(
            user = user,
            totalAmount = BigDecimal.ZERO
        )

        for (itemDto in dto.items) {
            val product = productRepo.findByIdOrNull(itemDto.productId)
                ?: throw ResourceNotFoundException("Product with id ${itemDto.productId} not found")

            if (product.count < itemDto.count) {
                throw InsufficientStockException("Product '${product.name}' is out of stock. Available: ${product.count}")
            }

            val itemTotalAmount = product.price.multiply(BigDecimal(itemDto.count))
            totalAmount = totalAmount.add(itemTotalAmount)

            product.count -= itemDto.count
            productRepo.save(product)

            val transactionItem = TransactionItem(
                product = product,
                count = itemDto.count,
                amount = product.price,
                totalAmount = itemTotalAmount,
                transaction = transaction
            )
            transactionItems.add(transactionItem)
        }

        if (user.balance < totalAmount) {
            throw InsufficientBalanceException("Insufficient balance. Required: $totalAmount, Available: ${user.balance}")
        }

        user.balance = user.balance.subtract(totalAmount)
        userRepo.save(user)

        transaction.totalAmount = totalAmount
        transaction.items = transactionItems

        val savedTransaction = transactionRepo.save(transaction)

        return transactionMapper.toResponseDto(savedTransaction, savedTransaction.items)
    }

    fun getUserPurchasedItems(userId: Long): List<TransactionItemResponseDto> {
        if (!userRepo.existsById(userId)) throw ResourceNotFoundException("User not found")
        val items = transactionItemRepo.findByTransactionUserId(userId)
        return items.map { transactionItemMapper.toResponseDto(it) }
    }

    fun getItemsByTransactionId(transactionId: Long): List<TransactionItemResponseDto> {
        val items = transactionItemRepo.findByTransactionId(transactionId)
        return items.map { transactionItemMapper.toResponseDto(it) }
    }

    fun getAllTransactions(pageable: Pageable): Page<TransactionResponseDto> {
        return transactionRepo.findAllByOrderByDateDesc(pageable).map {
            transactionMapper.toResponseDto(it, it.items)
        }
    }
}