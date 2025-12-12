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
import uz.pdp.transactionv.dto.CategoryCreateDto
import uz.pdp.transactionv.dto.CategoryResponseDto
import uz.pdp.transactionv.dto.CategoryUpdateDto
import uz.pdp.transactionv.service.CategoryService

@RestController
@RequestMapping("/categories")
@Tag(name = "Category", description = "Kategoriyalarni boshqarish API")
class CategoryController(
    private val categoryService: CategoryService

) {

    @PostMapping
    @Operation(
        summary = "Yangi kategoriya yaratish",
        description = "Mahsulotlar uchun yangi kategoriya qo'shadi",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Kategoriya muvaffaqiyatli yaratildi"
            )
        ]
    )
    fun create(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Yangi kategoriya ma'lumotlari",
            required = true,
            content = [Content(
                mediaType = "application/json",
                schema = Schema(implementation = CategoryCreateDto::class),
                examples = [
                    ExampleObject(
                        name = "Elektronika",
                        value = """{"name": "Elektronika", "order": 1, "description": "Elektron qurilmalar va aksessuarlar"}"""
                    ),
                    ExampleObject(
                        name = "Kiyim-kechak",
                        value = """{"name": "Kiyim-kechak", "order": 2, "description": "Erkaklar va ayollar kiyimlari"}"""
                    )
                ]
            )]
        )
        @RequestBody dto: CategoryCreateDto
    ): ResponseEntity<CategoryResponseDto> {
        return ResponseEntity.ok(categoryService.createCategory(dto))
    }

    @PutMapping("/{id}")
    @Operation(
        summary = "Kategoriya ma'lumotlarini yangilash",
        description = "Berilgan ID bo'yicha kategoriya ma'lumotlarini yangilaydi",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Kategoriya muvaffaqiyatli yangilandi"
            ),
            ApiResponse(
                responseCode = "404",
                description = "Kategoriya topilmadi"
            )
        ]
    )
    fun update(
        @Parameter(description = "Kategoriya ID", example = "1")
        @PathVariable id: Long,
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Yangilangan kategoriya ma'lumotlari",
            required = true,
            content = [Content(
                mediaType = "application/json",
                schema = Schema(implementation = CategoryCreateDto::class),
                examples = [
                    ExampleObject(
                        name = "Yangilangan Elektronika",
                        value = """{"name": "Yangilangan Elektronika", "order": 1, "description": "Yangilangan elektron qurilmalar"}"""
                    )
                ]
            )]
        )
        @RequestBody dto: CategoryUpdateDto
    ): ResponseEntity<CategoryResponseDto> {
        return ResponseEntity.ok(categoryService.updateCategory(id, dto))
    }


    @GetMapping
    @Operation(
        summary = "Barcha kategoriyalarni olish",
        description = "Barcha kategoriyalar ro'yxati (tartib bo'yicha saralangan)"
    )
    fun getAll(): ResponseEntity<List<CategoryResponseDto>> {
        return ResponseEntity.ok(categoryService.getAllCategories())
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Kategoriyani ID bo'yicha olish",
        description = "Berilgan ID bo'yicha kategoriya ma'lumotlarini qaytaradi"
    )
    fun getById(
        @Parameter(description = "Kategoriya ID", example = "1")
        @PathVariable id: Long
    ): ResponseEntity<CategoryResponseDto> {
        return ResponseEntity.ok(categoryService.getCategoryById(id))
    }

    @DeleteMapping("/{id}")
    @Operation(
        summary = "Kategoriyani o'chirish",
        description = "Berilgan ID bo'yicha kategoriyani o'chiradi",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Kategoriya muvaffaqiyatli o'chirildi"
            ),
            ApiResponse(
                responseCode = "404",
                description = "Kategoriya topilmadi"
            )
        ]
    )
    fun delete(
        @Parameter(description = "Kategoriya ID", example = "1")
        @PathVariable id: Long
    ): ResponseEntity<String> {
        categoryService.delete(id)
        println("Category with ID $id has been deleted.")
        return ResponseEntity.ok("Category deleted successfully")
    }
}