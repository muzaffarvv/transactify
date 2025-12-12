package uz.pdp.transactionv.repo

import org.springframework.stereotype.Repository
import uz.pdp.transactionv.base.BaseRepo
import uz.pdp.transactionv.model.User
import java.util.Optional

@Repository
interface UserRepo : BaseRepo<User> {
    fun findByUsername(username: String): Optional<User>
    fun existsByUsername(username: String): Boolean
}
