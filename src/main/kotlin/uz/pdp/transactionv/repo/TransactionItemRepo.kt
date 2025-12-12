package uz.pdp.transactionv.repo

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Repository
import uz.pdp.transactionv.base.BaseRepo
import uz.pdp.transactionv.model.TransactionItem

@Repository
interface TransactionItemRepo : BaseRepo<TransactionItem> {
    fun findByTransactionId(transactionId: Long): List<TransactionItem>
    fun findByTransactionUserId(userId: Long): List<TransactionItem>
    fun findAllByOrderByIdDesc(pageable: Pageable): Page<TransactionItem>
}
