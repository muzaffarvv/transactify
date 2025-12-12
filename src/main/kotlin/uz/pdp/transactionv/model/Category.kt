package uz.pdp.transactionv.model

import jakarta.persistence.*
import uz.pdp.transactionv.base.BaseModel

@Entity
@Table(name = "categories")
class Category(

    @Column(nullable = false, length = 100)
    var name: String,

    @Column(name = "display_order", nullable = false)
    var order: Int = 0,

    var description: String? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    var parent: Category? = null,

    @Column(nullable = false)
    var isLast: Boolean = true
) : BaseModel()

