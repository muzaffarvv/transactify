package uz.pdp.transactionv.repo

import org.springframework.stereotype.Repository
import uz.pdp.transactionv.base.BaseRepo
import uz.pdp.transactionv.model.Category

@Repository
interface CategoryRepo : BaseRepo<Category> {
    fun findByOrderByOrderAsc(): List<Category>
    fun existsByName(name: String): Boolean
    fun existsByNameAndIdNot(name: String, id: Long): Boolean
    fun findByParentId(parentId: Long): List<Category>
    fun countByParentId(parentId: Long): Long
}
