package uz.pdp.transactionv.repo

import org.springframework.stereotype.Repository
import uz.pdp.transactionv.base.BaseRepo
import uz.pdp.transactionv.model.Product

@Repository
interface ProductRepo : BaseRepo<Product> {
    fun findByCategoryId(categoryId: Long): List<Product>
    fun findByNameAndCategoryId(name: String, categoryId: Long): Product?
    fun existsByNameAndCategoryId(name: String, categoryId: Long): Boolean

}
