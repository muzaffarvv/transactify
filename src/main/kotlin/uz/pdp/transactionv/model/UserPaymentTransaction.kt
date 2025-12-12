package uz.pdp.transactionv.model

import com.fasterxml.jackson.annotation.JsonFormat
import jakarta.persistence.*
import uz.pdp.transactionv.base.BaseModel
import java.math.BigDecimal
import java.time.LocalDateTime

@Entity
@Table(name = "user_payment_transactions")
class UserPaymentTransaction(
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    var user: User,

    @Column(nullable = false, precision = 19, scale = 2)
    var amount: BigDecimal,

    @Column(nullable = false)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    var date: LocalDateTime = LocalDateTime.now()
) : BaseModel()