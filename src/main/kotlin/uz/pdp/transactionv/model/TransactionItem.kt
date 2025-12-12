package uz.pdp.transactionv.model
import com.fasterxml.jackson.databind.ser.Serializers
import jakarta.persistence.*
import uz.pdp.transactionv.base.BaseModel
import java.math.BigDecimal

@Entity
@Table(name = "transaction_items")
class TransactionItem(
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    var product: Product,

    @Column(nullable = false)
    var count: Int,

    @Column(nullable = false, precision = 19, scale = 2)
    var amount: BigDecimal,

    @Column(nullable = false, precision = 19, scale = 2)
    var totalAmount: BigDecimal,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "transaction_id", nullable = false)
    var transaction: Transaction
) : BaseModel()