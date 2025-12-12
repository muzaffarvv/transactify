package uz.pdp.transactionv.model

import jakarta.persistence.*
import uz.pdp.transactionv.base.BaseModel
import uz.pdp.transactionv.enums.UserRole
import java.math.BigDecimal

@Entity
@Table(name = "users")
class User(
    @Column(nullable = false, length = 120)
    var fullName: String,

    @Column(nullable = false, unique = true, length = 50)
    var username: String,

    @Column(nullable = false, precision = 19, scale = 2)
    var balance: BigDecimal = BigDecimal.ZERO,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    var role: UserRole = UserRole.USER
) : BaseModel()