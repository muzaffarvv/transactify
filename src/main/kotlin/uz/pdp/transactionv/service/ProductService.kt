package uz.pdp.transactionv.service

import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import uz.pdp.transactionv.base.BaseServiceImpl
import uz.pdp.transactionv.dto.ProductCreateDto
import uz.pdp.transactionv.dto.ProductResponseDto
import uz.pdp.transactionv.exceptions.DuplicateResourceException
import uz.pdp.transactionv.exceptions.ResourceNotFoundException
import uz.pdp.transactionv.mapper.ProductMapper
import uz.pdp.transactionv.model.Product
import uz.pdp.transactionv.repo.CategoryRepo
import uz.pdp.transactionv.repo.ProductRepo

import java.math.BigDecimal

@Service
class ProductService(
    private val productRepo: ProductRepo,
    private val categoryRepo: CategoryRepo,
    private val productMapper: ProductMapper
) : BaseServiceImpl<Product>(productRepo) {

    @Transactional
    fun createProduct(dto: ProductCreateDto): ProductResponseDto {
        val category = categoryRepo.findByIdOrNull(dto.categoryId)
            ?: throw ResourceNotFoundException("Category with id ${dto.categoryId} not found")

        val existingProduct = productRepo.findByNameAndCategoryId(dto.name, dto.categoryId)

        val product = if (existingProduct != null) {
            existingProduct.count += dto.count ?: 0
            existingProduct.price = dto.price ?: existingProduct.price
            super.update(existingProduct.id!!, existingProduct)
        } else {
            val newProduct = Product(
                name = dto.name,
                count = dto.count ?: 0,
                price = dto.price ?: BigDecimal.ZERO,
                category = category
            )
            super.create(newProduct)
        }

        return productMapper.toResponseDto(product)
    }

    @Transactional
    fun updateProduct(id: Long, dto: ProductCreateDto): ProductResponseDto {
        val product = super.getById(id)

        checkDuplicateProductName(product, dto)

        val category = categoryRepo.findByIdOrNull(dto.categoryId)
            ?: throw ResourceNotFoundException("Category with id ${dto.categoryId} not found")

        product.name = dto.name
        product.count = dto.count ?: product.count
        product.price = dto.price ?: product.price
        product.category = category

        val updated = super.update(id, product)
        return productMapper.toResponseDto(updated)
    }

    @Transactional(readOnly = true)
    fun getAllProducts(): List<ProductResponseDto> {
        return super.getAll().map { productMapper.toResponseDto(it) }
    }

    @Transactional(readOnly = true)
    fun getProductById(id: Long): ProductResponseDto {
        val product = super.getById(id)
        return productMapper.toResponseDto(product)
    }

    private fun checkDuplicateProductName(product: Product, dto: ProductCreateDto) {
        if ((product.name != dto.name || product.category.id != dto.categoryId)
            && productRepo.existsByNameAndCategoryId(dto.name, dto.categoryId)) {
            throw DuplicateResourceException("Product with name '${dto.name}' already exists in this category")
        }
    }
}
