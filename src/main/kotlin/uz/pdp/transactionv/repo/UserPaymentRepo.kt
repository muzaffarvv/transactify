package uz.pdp.transactionv.repo

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Repository
import uz.pdp.transactionv.base.BaseRepo
import uz.pdp.transactionv.model.UserPaymentTransaction

@Repository
interface UserPaymentRepo : BaseRepo<UserPaymentTransaction> {
    fun findByUserIdOrderByDateDesc(userId: Long): List<UserPaymentTransaction>
    fun findAllByOrderByDateDesc(pageable: Pageable): Page<UserPaymentTransaction>
}
