package uz.pdp.transactionv.service

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import uz.pdp.transactionv.base.BaseServiceImpl
import uz.pdp.transactionv.dto.CategoryCreateDto
import uz.pdp.transactionv.dto.CategoryResponseDto
import uz.pdp.transactionv.dto.CategoryUpdateDto
import uz.pdp.transactionv.exceptions.DuplicateResourceException
import uz.pdp.transactionv.mapper.CategoryMapper
import uz.pdp.transactionv.model.Category
import uz.pdp.transactionv.repo.CategoryRepo

@Service
class CategoryService(
    private val categoryRepo: CategoryRepo,
    private val categoryMapper: CategoryMapper
) : BaseServiceImpl<Category>(categoryRepo) {

    @Transactional
    fun createCategory(dto: CategoryCreateDto, parentId: Long? = null): CategoryResponseDto {
        existsByName(dto.name)

        val category = categoryMapper.createDtoToEntity(dto)

        parentId?.let {
            val parentCategory = super.getById(it)
            category.parent = parentCategory
            parentCategory.isLast = false
            super.update(parentCategory.id!!, parentCategory)
        }

        val savedCategory = super.create(category)
        return categoryMapper.toResponseDto(savedCategory)
    }

    fun getAllCategories(): List<CategoryResponseDto> {
        val categories = categoryRepo.findByOrderByOrderAsc()
        return categories.map { categoryMapper.toResponseDto(it) }
    }

    fun getCategoryById(id: Long): CategoryResponseDto {
        val category = super.getById(id)
        return categoryMapper.toResponseDto(category)
    }

    override fun delete(id: Long) {
        super.delete(id)
    }

    @Transactional
    fun updateCategory(id: Long, dto: CategoryUpdateDto): CategoryResponseDto {
        val category = super.getById(id)

        if (category.name != dto.name && categoryRepo.existsByNameAndIdNot(dto.name, id)) {
            throw DuplicateResourceException("Category with name '${dto.name}' already exists.")
        }

        val newParent: Category? = dto.parentId?.let {
            if (it == id) throw IllegalArgumentException("Category cannot be parent of itself")
            super.getById(it)
        }

        checkParentLoop(category.id!!, newParent)

        val oldParent = category.parent
        updateOldParentIsLast(oldParent, newParent?.id)

        newParent?.let {
            it.isLast = false
            super.update(it.id!!, it)
        }

        category.name = dto.name
        category.order = dto.order
        category.description = dto.description
        category.parent = newParent

        category.isLast = categoryRepo.countByParentId(category.id!!) == 0L

        val updatedCategory = super.update(id, category)
        return categoryMapper.toResponseDto(updatedCategory)
    }

    private fun checkParentLoop(categoryId: Long, newParent: Category?) {
        var currentParent = newParent
        while (currentParent != null) {
            if (currentParent.id == categoryId) {
                throw IllegalArgumentException("Parent loop detected")
            }
            currentParent = currentParent.parent?.let { super.getById(it.id!!) }
        }
    }

    private fun updateOldParentIsLast(oldParent: Category?, newParentId: Long?) {
        if (oldParent != null && oldParent.id != newParentId) {
            val siblingCount = categoryRepo.countByParentId(oldParent.id!!)
            if (siblingCount <= 1) {
                oldParent.isLast = true
                super.update(oldParent.id!!, oldParent)
            }
        }
    }

    private fun existsByName(name: String): Boolean {
        if (categoryRepo.existsByName(name)) {
            throw DuplicateResourceException("Category with name '$name' already exists.")
        } else {
            return false
        }
    }
}