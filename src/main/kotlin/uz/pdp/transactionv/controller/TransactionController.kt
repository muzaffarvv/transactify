package uz.pdp.transactionv.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.ExampleObject
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.data.domain.Pageable
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import uz.pdp.transactionv.dto.PageResponse
import uz.pdp.transactionv.dto.TransactionCreateDto
import uz.pdp.transactionv.dto.TransactionItemResponseDto
import uz.pdp.transactionv.dto.TransactionResponseDto
import uz.pdp.transactionv.exceptions.ErrorResponse
import uz.pdp.transactionv.service.TransactionService

@RestController
@RequestMapping("/transactions")
@Tag(name = "Transaction", description = "Tranzaksiyalarni boshqarish API")
class TransactionController(
    private val transactionService: TransactionService
) {

    @PostMapping("/buy")
    @Operation(
        summary = "Mahsulot sotib olish",
        description = """
            Bir nechta mahsulotlarni sotib olish. 
            Foydalanuvchi hisobidan pul yechiladi va mahsulotlar soni kamayadi.
            Agar mablag' yoki mahsulot yetarli bo'lmasa, xatolik qaytariladi.
        """,
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Sotib olish muvaffaqiyatli amalga oshirildi"
            ),
            ApiResponse(
                responseCode = "400",
                description = "Mablag' yoki mahsulot yetarli emas",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))]
            ),
            ApiResponse(
                responseCode = "404",
                description = "Foydalanuvchi yoki mahsulot topilmadi",
                content = [Content(schema = Schema(implementation = ErrorResponse::class))]
            )
        ]
    )
    fun buyProducts(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Sotib olish uchun kerakli ma'lumotlar",
            required = true,
            content = [Content(
                mediaType = "application/json",
                schema = Schema(implementation = TransactionCreateDto::class),
                examples = [
                    ExampleObject(
                        name = "Bitta mahsulot sotib olish",
                        value = """{
                            "userId": 1,
                            "items": [
                                {
                                    "productId": 1,
                                    "count": 2,
                                    "amount": 1200.00
                                }
                            ]
                        }"""
                    ),
                    ExampleObject(
                        name = "Bir nechta mahsulot sotib olish",
                        value = """{
                            "userId": 1,
                            "items": [
                                {
                                    "productId": 1,
                                    "count": 2,
                                    "amount": 1200.00
                                },
                                {
                                    "productId": 2,
                                    "count": 1,
                                    "amount": 500.00
                                }
                            ]
                        }"""
                    )
                ]
            )]
        )
        @RequestBody dto: TransactionCreateDto
    ): ResponseEntity<TransactionResponseDto> {
        return ResponseEntity.ok(transactionService.buy(dto))
    }

    @GetMapping("/{id}/items")
    @Operation(
        summary = "Tranzaksiya mahsulotlarini ko'rish",
        description = "Aniq bir tranzaksiya ichidagi barcha mahsulotlarni ko'rsatadi"
    )
    fun getTransactionItems(
        @Parameter(description = "Tranzaksiya ID", example = "1")
        @PathVariable id: Long
    ): ResponseEntity<List<TransactionItemResponseDto>> {
        return ResponseEntity.ok(transactionService.getItemsByTransactionId(id))
    }

    @GetMapping("/history")
    @Operation(
        summary = "Barcha tranzaksiyalar tarixi (Admin)",
        description = """
            Tizimda amalga oshirilgan barcha tranzaksiyalar ro'yxati.
            Sahifalash qo'llab-quvvatlanadi (?page=0&size=10).
            Eng yangi tranzaksiyalar birinchi bo'ladi.
        """,
        parameters = [
            Parameter(name = "page", description = "Sahifa raqami (0 dan boshlanadi)", example = "0"),
            Parameter(name = "size", description = "Har sahifada ko'rsatiladigan elementlar soni", example = "10"),
            Parameter(name = "sort", description = "Saralash (masalan: date,desc)", example = "date,desc")
        ]
    )
    fun getAllTransactions(
        pageable: Pageable
    ): ResponseEntity<PageResponse<TransactionResponseDto>> {
        val pageResult = transactionService.getAllTransactions(pageable)
        return ResponseEntity.ok(
            PageResponse(
                content = pageResult.content,
                page = pageResult.number,
                size = pageResult.size,
                totalElements = pageResult.totalElements,
                totalPages = pageResult.totalPages,
                last = pageResult.isLast
            )
        )
    }
}