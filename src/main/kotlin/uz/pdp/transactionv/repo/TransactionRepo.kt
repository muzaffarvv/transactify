package uz.pdp.transactionv.repo

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Repository
import uz.pdp.transactionv.base.BaseRepo
import uz.pdp.transactionv.model.Transaction

@Repository
interface TransactionRepo : BaseRepo<Transaction> {
    fun findByUserId(userId: Long): List<Transaction>
    fun findAllByOrderByDateDesc(pageable: Pageable): Page<Transaction>
}
