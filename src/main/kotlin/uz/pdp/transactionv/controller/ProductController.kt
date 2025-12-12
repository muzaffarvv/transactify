package uz.pdp.transactionv.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.ExampleObject
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import uz.pdp.transactionv.dto.ProductCreateDto
import uz.pdp.transactionv.dto.ProductResponseDto
import uz.pdp.transactionv.exceptions.ErrorResponse
import uz.pdp.transactionv.service.ProductService

@RestController
@RequestMapping("/products")
@Tag(name = "Product", description = "Mahsulotlarni boshqarish API")
class ProductController(
    private val productService: ProductService
) {

    @PostMapping
    @Operation(
        summary = "Yangi mahsulot yaratish",
        description = "Tizimga yangi mahsulot qo'shadi.",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Mahsulot muvaffaqiyatli yaratildi"
            ),
            ApiResponse(
                responseCode = "404",
                description = "Kategoriya topilmadi",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))]
            )
        ]
    )
    fun create(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Yangi mahsulot ma'lumotlari",
            required = true,
            content = [Content(
                mediaType = "application/json",
                schema = Schema(implementation = ProductCreateDto::class),
                examples = [
                    ExampleObject(
                        name = "iPhone",
                        value = """{"name": "iPhone 15 Pro", "categoryId": 1, "count": 18, "price": 1200.00}"""
                    ),
                    ExampleObject(
                        name = "Laptop",
                        value = """{"name": "MacBook Pro M3", "categoryId": 1, "count": 22, "price": 2500.00}"""
                    ),
                    ExampleObject(
                        name = "Ko'ylak",
                        value = """{"name": "Erkaklar ko'ylagi", "categoryId": 2, "count": 19, "price": 80.00}"""
                    )
                ]
            )]
        )
        @RequestBody dto: ProductCreateDto
    ): ResponseEntity<ProductResponseDto> {
        return ResponseEntity.ok(productService.createProduct(dto))
    }

    @PutMapping("/{id}")
    @Operation(
        summary = "Mahsulotni yangilash",
        description = "Berilgan ID bo'yicha mahsulot ma'lumotlarini yangilaydi.",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Mahsulot muvaffaqiyatli yangilandi"
            ),
            ApiResponse(
                responseCode = "404",
                description = "Mahsulot yoki kategoriya topilmadi",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))]
            )
        ]
    )
    fun update(
        @Parameter(description = "Mahsulot ID", example = "1")
        @PathVariable id: Long,
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Yangilangan mahsulot ma'lumotlari",
            required = true,
            content = [Content(
                mediaType = "application/json",
                schema = Schema(implementation = ProductCreateDto::class)
            )]
        )
        @RequestBody dto: ProductCreateDto
    ): ResponseEntity<ProductResponseDto> {
        return ResponseEntity.ok(productService.updateProduct(id, dto))
    }

    @GetMapping
    @Operation(
        summary = "Barcha mahsulotlarni olish",
        description = "Tizimda mavjud barcha mahsulotlar ro'yxati"
    )
    fun getAll(): ResponseEntity<List<ProductResponseDto>> {
        return ResponseEntity.ok(productService.getAllProducts())
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Mahsulotni ID bo'yicha olish",
        description = "Berilgan ID bo'yicha mahsulot ma'lumotlarini qaytaradi"
    )
    fun getById(
        @Parameter(description = "Mahsulot ID", example = "1")
        @PathVariable id: Long
    ): ResponseEntity<ProductResponseDto> {
        return ResponseEntity.ok(productService.getProductById(id))
    }
}