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
import uz.pdp.transactionv.dto.*
import uz.pdp.transactionv.exceptions.ErrorResponse
import uz.pdp.transactionv.mapper.UserPaymentTransactionMapper
import uz.pdp.transactionv.repo.UserPaymentRepo
import uz.pdp.transactionv.service.TransactionService
import uz.pdp.transactionv.service.UserService


@RestController
@RequestMapping("/users")
@Tag(name = "User", description = "Foydalanuvchilarni boshqarish API")
class UserController(
    private val userService: UserService,
    private val transactionService: TransactionService,
    private val userPaymentRepo: UserPaymentRepo,
    private val userPaymentMapper: UserPaymentTransactionMapper
) {

    @PostMapping
    @Operation(
        summary = "Yangi foydalanuvchi yaratish",
        description = "Yangi foydalanuvchi qo'shadi. Default role: USER",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Foydalanuvchi muvaffaqiyatli yaratildi",
                content = [Content(
                    mediaType = "application/json",
                    schema = Schema(implementation = UserDto::class)
                )]
            ),
            ApiResponse(
                responseCode = "409",
                description = "Username allaqachon mavjud",
                content = [Content(
                    mediaType = "application/json",
                    schema = Schema(implementation = ErrorResponse::class)
                )]
            )
        ]
    )
    fun create(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Yangi foydalanuvchi ma'lumotlari",
            required = true,
            content = [Content(
                mediaType = "application/json",
                schema = Schema(implementation = UserCreateDto::class),
                examples = [
                    ExampleObject(
                        name = "USER roli bilan",
                        value = """{"fullName": "Abbos Abdullayev", "username": "kiki", "role": "USER"}"""
                    ),
                    ExampleObject(
                        name = "ADMIN roli bilan",
                        value = """{"fullName": "Admin User", "username": "admin", "role": "ADMIN"}"""
                    )
                ]
            )]
        )
        @RequestBody dto: UserCreateDto
    ): ResponseEntity<UserDto> {
        return ResponseEntity.ok(userService.create(dto))
    }

    @PutMapping("/{id}")
    @Operation(
        summary = "Foydalanuvchini yangilash",
        description = "Berilgan ID bo'yicha foydalanuvchi ma'lumotlarini yangilaydi",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Foydalanuvchi muvaffaqiyatli yangilandi",
                content = [Content(
                    mediaType = "application/json",
                    schema = Schema(implementation = UserResponseDto::class)
                )]
            ),
            ApiResponse(
                responseCode = "404",
                description = "Foydalanuvchi topilmadi",
                content = [Content(
                    mediaType = "application/json",
                    schema = Schema(implementation = ErrorResponse::class)
                )]
            )
        ]
    )
    fun update(
        @Parameter(description = "Foydalanuvchi ID", example = "1")
        @PathVariable id: Long,
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Yangilanish ma'lumotlari",
            required = true,
            content = [Content(
                mediaType = "application/json",
                schema = Schema(implementation = UserDto::class),
                examples = [
                    ExampleObject(
                        name = "Yangilangan foydalanuvchi",
                        value = """{"fullName": "Abbos Abdullayev", "username": "tito", "balance": 5000, "role": "USER"}"""
                    )
                ]
            )]
        )
        @RequestBody dto: UserDto
    ): ResponseEntity<UserResponseDto> {
        return ResponseEntity.ok(userService.update(id, dto))
    }

    @GetMapping
    @Operation(
        summary = "Barcha foydalanuvchilarni olish",
        description = "Tizimda ro'yxatdan o'tgan barcha foydalanuvchilar ro'yxati"
    )
    fun getAllUsers(): ResponseEntity<List<UserDto>> {
        return ResponseEntity.ok(userService.getAllUsers())
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Foydalanuvchini ID bo'yicha olish",
        description = "Berilgan ID bo'yicha foydalanuvchi ma'lumotlarini qaytaradi"
    )
    fun getUserById(
        @Parameter(description = "Foydalanuvchi ID", example = "1")
        @PathVariable id: Long
    ): ResponseEntity<UserResponseDto> {
        return ResponseEntity.ok(userService.getUserById(id))
    }

    @PostMapping("/{id}/deposit")
    @Operation(
        summary = "Hisobga pul o'tkazish",
        description = "Foydalanuvchi hisobiga pul qo'shadi va to'lov tarixiga yozadi",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Pul muvaffaqiyatli o'tkazildi"
            ),
            ApiResponse(
                responseCode = "404",
                description = "Foydalanuvchi topilmadi"
            )
        ]
    )
    fun deposit(
        @Parameter(description = "Foydalanuvchi ID", example = "1")
        @PathVariable id: Long,

        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Qo'shiladigan summa",
            required = true,
            content = [Content(
                mediaType = "application/json",
                schema = Schema(implementation = DepositRequestDto::class),
                examples = [
                    ExampleObject(
                        name = "500 so'm qo'shish",
                        value = """{"amount": 500.00}"""
                    ),
                    ExampleObject(
                        name = "1000 so'm qo'shish",
                        value = """{"amount": 1000.00}"""
                    )
                ]
            )]
        )
        @RequestBody dto: DepositRequestDto
    ): ResponseEntity<UserDto> {
        return ResponseEntity.ok(userService.deposit(id, dto))
    }

    @GetMapping("/{id}/deposit-history")
    @Operation(
        summary = "Pul o'tkazmalari tarixi",
        description = "Foydalanuvchi hisobiga o'tkazilgan barcha to'lovlar tarixi (desc)"
    )
    fun getDepositHistory(
        @Parameter(description = "Foydalanuvchi ID", example = "1")
        @PathVariable id: Long
    ): ResponseEntity<List<UserPaymentTransactionResponseDto>> {
        val history = userPaymentRepo.findByUserIdOrderByDateDesc(id)
        return ResponseEntity.ok(history.map { userPaymentMapper.toResponseDto(it) })
    }

    @GetMapping("/{id}/purchased-items")
    @Operation(
        summary = "Sotib olingan mahsulotlar tarixi",
        description = "Foydalanuvchi sotib olgan barcha mahsulotlar ro'yxati"
    )
    fun getPurchasedItems(
        @Parameter(description = "Foydalanuvchi ID", example = "1")
        @PathVariable id: Long
    ): ResponseEntity<List<TransactionItemResponseDto>> {
        return ResponseEntity.ok(transactionService.getUserPurchasedItems(id))
    }
}