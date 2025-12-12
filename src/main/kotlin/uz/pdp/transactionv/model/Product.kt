package uz.pdp.transactionv.model

import jakarta.persistence.*
import uz.pdp.transactionv.base.BaseModel
import java.math.BigDecimal

@Entity
@Table(name = "products")
class Product(
    @Column(nullable = false, length = 100)
    var name: String,

    @Column(nullable = false)
    var count: Int = 0,

    @Column(nullable = false, precision = 19, scale = 2)
    var price: BigDecimal,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    var category: Category
) : BaseModel()