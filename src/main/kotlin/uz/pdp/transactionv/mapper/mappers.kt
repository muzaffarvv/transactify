package uz.pdp.transactionv.mapper

import org.springframework.stereotype.Component
import uz.pdp.transactionv.base.DtoMapper
import uz.pdp.transactionv.dto.*
import uz.pdp.transactionv.model.*
import uz.pdp.transactionv.repo.CategoryRepo
import uz.pdp.transactionv.repo.ProductRepo
import uz.pdp.transactionv.repo.UserRepo
import java.math.BigDecimal

@Component
class UserMapper : DtoMapper<User, UserDto> {

    override fun toDto(entity: User): UserDto {
        return UserDto(
            fullName = entity.fullName,
            username = entity.username,
            balance = entity.balance,
            role = entity.role
        ).apply { id = entity.id }
    }

    override fun toEntity(dto: UserDto): User {
        return User(
            fullName = dto.fullName,
            username = dto.username,
            balance = dto.balance,
            role = dto.role
        ).apply { id = dto.id }
    }

    fun toResponseDto(entity: User): UserResponseDto {
        return UserResponseDto(
            id = entity.id!!,
            fullName = entity.fullName,
            username = entity.username,
            balance = entity.balance,
            role = entity.role
        )
    }

    fun createDtoToEntity(dto: UserCreateDto): User {
        return User(
            fullName = dto.fullName,
            username = dto.username,
            role = dto.role
        )
    }
}

@Component
class CategoryMapper : DtoMapper<Category, CategoryDto> {

    override fun toDto(entity: Category): CategoryDto {
        return CategoryDto(
            name = entity.name,
            order = entity.order,
            description = entity.description
        ).apply { id = entity.id }
    }

    override fun toEntity(dto: CategoryDto): Category {
        return Category(
            name = dto.name,
            order = dto.order,
            description = dto.description
        ).apply { id = dto.id }
    }

    fun toResponseDto(entity: Category): CategoryResponseDto {
        return CategoryResponseDto(
            id = entity.id!!,
            name = entity.name,
            order = entity.order,
            description = entity.description
        )
    }

    fun createDtoToEntity(dto: CategoryCreateDto): Category {
        return Category(
            name = dto.name,
            order = dto.order,
            description = dto.description
        )
    }
}

@Component
class ProductMapper(
    private val categoryRepository: CategoryRepo
) : DtoMapper<Product, ProductDto> {

    override fun toDto(entity: Product): ProductDto {
        return ProductDto(
            name = entity.name,
            count = entity.count,
            price = entity.price,
            categoryId = entity.category.id!!
        ).apply { id = entity.id }
    }

    override fun toEntity(dto: ProductDto): Product {
        val category = categoryRepository.findById(dto.categoryId)
            .orElseThrow { NoSuchElementException("Category not found") }
        return Product(
            name = dto.name,
            count = 0,
            price = BigDecimal.ZERO,
            category = category
        ).apply { id = dto.id }
    }

    fun toResponseDto(entity: Product): ProductResponseDto {
        return ProductResponseDto(
            id = entity.id!!,
            name = entity.name,
            categoryName = entity.category.name,
            categoryId = entity.category.id!!
        )
    }

    fun createDtoToEntity(dto: ProductCreateDto): Product {
        val category = categoryRepository.findById(dto.categoryId)
            .orElseThrow { NoSuchElementException("Category not found") }

        return Product(
            name = dto.name,
            count = dto.count ?: 0,
            price = dto.price ?: BigDecimal.ZERO,
            category = category
        )
    }
}

@Component
class TransactionMapper(
    private val userRepository: UserRepo,
    private val transactionItemMapper: TransactionItemMapper
) : DtoMapper<Transaction, TransactionDto> {

    override fun toDto(entity: Transaction): TransactionDto {
        return TransactionDto(
            userId = entity.user.id!!,
            totalAmount = entity.totalAmount,
            date = entity.date
        ).apply { id = entity.id }
    }

    override fun toEntity(dto: TransactionDto): Transaction {
        val user = userRepository.findById(dto.userId)
            .orElseThrow { NoSuchElementException("User not found") }

        return Transaction(
            user = user,
            totalAmount = dto.totalAmount,
            date = dto.date
        ).apply { id = dto.id }
    }

    fun toResponseDto(entity: Transaction, items: List<TransactionItem>): TransactionResponseDto {
        return TransactionResponseDto(
            id = entity.id!!,
            userId = entity.user.id!!,
            username = entity.user.username,
            totalAmount = entity.totalAmount,
            date = entity.date,
            items = items.map { transactionItemMapper.toResponseDto(it) }
        )
    }
}

@Component
class TransactionItemMapper(
    private val productRepository: ProductRepo
) : DtoMapper<TransactionItem, TransactionItemDto> {

    override fun toDto(entity: TransactionItem): TransactionItemDto {
        return TransactionItemDto(
            productId = entity.product.id!!,
            count = entity.count,
            amount = entity.amount,
            totalAmount = entity.totalAmount,
            transactionId = entity.transaction.id!!
        ).apply { id = entity.id }
    }

    override fun toEntity(dto: TransactionItemDto): TransactionItem {
        val product = productRepository.findById(dto.productId)
            .orElseThrow { NoSuchElementException("Product not found") }

        return TransactionItem(
            product = product,
            count = dto.count,
            amount = dto.amount,
            totalAmount = dto.totalAmount,
            transaction = Transaction(
                user = User("", ""),
                totalAmount = dto.totalAmount
            )
        ).apply { id = dto.id }
    }

    fun toResponseDto(entity: TransactionItem): TransactionItemResponseDto {
        return TransactionItemResponseDto(
            id = entity.id!!,
            productId = entity.product.id!!,
            productName = entity.product.name,
            count = entity.count,
            amount = entity.amount,
            totalAmount = entity.totalAmount
        )
    }
}

@Component
class UserPaymentTransactionMapper(
    private val userRepository: UserRepo
) : DtoMapper<UserPaymentTransaction, UserPaymentTransactionDto> {

    override fun toDto(entity: UserPaymentTransaction): UserPaymentTransactionDto {
        return UserPaymentTransactionDto(
            userId = entity.user.id!!,
            amount = entity.amount,
            date = entity.date
        ).apply { id = entity.id }
    }

    override fun toEntity(dto: UserPaymentTransactionDto): UserPaymentTransaction {
        val user = userRepository.findById(dto.userId)
            .orElseThrow { NoSuchElementException("User not found") }

        return UserPaymentTransaction(
            user = user,
            amount = dto.amount,
            date = dto.date
        ).apply { id = dto.id }
    }

    fun toResponseDto(entity: UserPaymentTransaction): UserPaymentTransactionResponseDto {
        return UserPaymentTransactionResponseDto(
            id = entity.id!!,
            userId = entity.user.id!!,
            username = entity.user.username,
            amount = entity.amount,
            date = entity.date
        )
    }

    fun createDtoToEntity(dto: UserPaymentTransactionCreateDto): UserPaymentTransaction {
        val user = userRepository.findById(dto.userId)
            .orElseThrow { NoSuchElementException("User not found") }

        return UserPaymentTransaction(
            user = user,
            amount = dto.amount
        )
    }
}