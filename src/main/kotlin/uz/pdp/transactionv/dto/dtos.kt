package uz.pdp.transactionv.dto

import io.swagger.v3.oas.annotations.media.Schema
import uz.pdp.transactionv.base.BaseDto
import uz.pdp.transactionv.enums.UserRole
import java.math.BigDecimal
import java.time.LocalDateTime

@Schema(description = "User DTO")
data class UserDto(
    @Schema(description = "Foydalanuvchi to'liq ismi", example = "Abbos Abdullayev")
    var fullName: String,

    @Schema(description = "Username (unikal)", example = "abbos123")
    var username: String,

    @Schema(description = "Hisob balansi", example = "1500.00")
    var balance: BigDecimal = BigDecimal.ZERO,

    @Schema(description = "Foydalanuvchi roli", example = "USER")
    var role: UserRole = UserRole.USER
) : BaseDto()

@Schema(description = "Yangi foydalanuvchi yaratish DTO")
data class UserCreateDto(
    @Schema(description = "Foydalanuvchi to'liq ismi", example = "Abbos Abdullayev", required = true)
    var fullName: String,

    @Schema(description = "Username (unikal)", example = "abbos123", required = true)
    var username: String,

    @Schema(description = "Foydalanuvchi roli", example = "USER")
    var role: UserRole = UserRole.USER
)

@Schema(description = "Foydalanuvchi response DTO")
data class UserResponseDto(
    @Schema(description = "Foydalanuvchi ID", example = "1")
    val id: Long,

    @Schema(description = "Foydalanuvchi to'liq ismi", example = "Abbos Abdullayev")
    val fullName: String,

    @Schema(description = "Username", example = "abbos123")
    val username: String,

    @Schema(description = "Hisob balansi", example = "1500.00")
    val balance: BigDecimal,

    @Schema(description = "Foydalanuvchi roli", example = "USER")
    val role: UserRole
)

@Schema(description = "Hisobga pul qo'shish DTO")
data class DepositRequestDto(
    @Schema(description = "Qo'shiladigan summa", example = "500.00", required = true)
    var amount: BigDecimal
)


@Schema(description = "Kategoriya DTO")
data class CategoryDto(
    @Schema(description = "Kategoriya nomi", example = "Elektronika")
    var name: String,

    @Schema(description = "Tartib raqami", example = "1")
    var order: Int,

    @Schema(description = "Tavsif", example = "Elektron qurilmalar")
    var description: String?
) : BaseDto()

@Schema(description = "Yangi kategoriya yaratish DTO")
data class CategoryCreateDto(
    @Schema(description = "Kategoriya nomi", example = "Elektronika", required = true)
    var name: String,

    @Schema(description = "Tartib raqami", example = "1", required = true)
    var order: Int,

    @Schema(description = "Tavsif", example = "Elektron qurilmalar")
    var description: String
)

data class CategoryUpdateDto(
    @Schema(description = "Kategoriya nomi", example = "Elektronika", required = true)
    var name: String,

    @Schema(description = "Tartib raqami", example = "1", required = true)
    var order: Int,

    @Schema(description = "Kategoriya ID", example = "1", required = true)
    var parentId: Long? = null,

    @Schema(description = "Tavsif", example = "Elektron qurilmalar")
    var description: String
)

@Schema(description = "Kategoriya response DTO")
data class CategoryResponseDto(
    @Schema(description = "Kategoriya ID", example = "1")
    val id: Long,

    @Schema(description = "Kategoriya nomi", example = "Elektronika")
    val name: String,

    @Schema(description = "Tartib raqami", example = "1")
    val order: Int,

    @Schema(description = "Tavsif", example = "Elektron qurilmalar")
    val description: String?
)


@Schema(description = "Mahsulot DTO")
data class ProductDto(
    @Schema(description = "Mahsulot nomi", example = "iPhone 15 Pro")
    var name: String,

    @Schema(description = "Mahsulot soni", example = "10")
    var count: Int ?,

    @Schema(description = "Mahsulot narxi", example = "1200.00")
    var price: BigDecimal ?,

    @Schema(description = "Kategoriya ID", example = "1")
    var categoryId: Long
) : BaseDto()

@Schema(description = "Yangi mahsulot yaratish DTO")
data class ProductCreateDto(
    @Schema(description = "Mahsulot nomi", example = "iPhone 15 Pro", required = true)
    var name: String,

    @Schema(description = "Mahsulot soni", example = "10")
    var count: Int ?,

    @Schema(description = "Mahsulot narxi", example = "1200.00")
    var price: BigDecimal ?,

    @Schema(description = "Kategoriya ID", example = "1", required = true)
    var categoryId: Long
)

@Schema(description = "Mahsulot response DTO")
data class ProductResponseDto(
    @Schema(description = "Mahsulot ID", example = "1")
    val id: Long,

    @Schema(description = "Mahsulot nomi", example = "iPhone 15 Pro")
    val name: String,

    @Schema(description = "Kategoriya nomi", example = "Elektronika")
    val categoryName: String,

    @Schema(description = "Kategoriya ID", example = "1")
    val categoryId: Long
)


@Schema(description = "Tranzaksiya DTO")
data class TransactionDto(
    @Schema(description = "Foydalanuvchi ID", example = "1")
    var userId: Long,

    @Schema(description = "Jami summa", example = "2500.00")
    var totalAmount: BigDecimal,

    @Schema(description = "Tranzaksiya sanasi", example = "2024-12-11T10:30:00")
    var date: LocalDateTime = LocalDateTime.now()
) : BaseDto()

@Schema(description = "Yangi tranzaksiya yaratish DTO (Sotib olish)")
data class TransactionCreateDto(
    @Schema(description = "Foydalanuvchi ID", example = "1", required = true)
    var userId: Long,

    @Schema(description = "Sotib olingan mahsulotlar ro'yxati", required = true)
    var items: List<TransactionItemCreateDto>
)

@Schema(description = "Tranzaksiya response DTO")
data class TransactionResponseDto(
    @Schema(description = "Tranzaksiya ID", example = "1")
    val id: Long,

    @Schema(description = "Foydalanuvchi ID", example = "1")
    val userId: Long,

    @Schema(description = "Username", example = "abbos123")
    val username: String,

    @Schema(description = "Jami summa", example = "2500.00")
    val totalAmount: BigDecimal,

    @Schema(description = "Tranzaksiya sanasi", example = "2024-12-11T10:30:00")
    val date: LocalDateTime,

    @Schema(description = "Tranzaksiya ichidagi mahsulotlar")
    val items: List<TransactionItemResponseDto>
)


@Schema(description = "Tranzaksiya item DTO")
data class TransactionItemDto(
    @Schema(description = "Mahsulot ID", example = "1")
    var productId: Long,

    @Schema(description = "Soni", example = "2")
    var count: Int,

    @Schema(description = "Bitta mahsulot narxi", example = "1200.00")
    var amount: BigDecimal,

    @Schema(description = "Jami summa", example = "2400.00")
    var totalAmount: BigDecimal,

    @Schema(description = "Tranzaksiya ID", example = "1")
    var transactionId: Long
) : BaseDto()

@Schema(description = "Tranzaksiya item yaratish DTO")
data class TransactionItemCreateDto(
    @Schema(description = "Mahsulot ID", example = "1", required = true)
    var productId: Long,

    @Schema(description = "Soni", example = "2", required = true)
    var count: Int,

    @Schema(description = "Mahsulot narxi", example = "1200.00", required = true)
    var amount: BigDecimal
)

@Schema(description = "Tranzaksiya item response DTO")
data class TransactionItemResponseDto(
    @Schema(description = "Item ID", example = "1")
    val id: Long,

    @Schema(description = "Mahsulot ID", example = "1")
    val productId: Long,

    @Schema(description = "Mahsulot nomi", example = "iPhone 15 Pro")
    val productName: String,

    @Schema(description = "Soni", example = "2")
    val count: Int,

    @Schema(description = "Bitta mahsulot narxi", example = "1200.00")
    val amount: BigDecimal,

    @Schema(description = "Jami summa", example = "2400.00")
    val totalAmount: BigDecimal
)


@Schema(description = "Foydalanuvchi to'lov DTO")
data class UserPaymentTransactionDto(
    @Schema(description = "Foydalanuvchi ID", example = "1")
    var userId: Long,

    @Schema(description = "To'lov summasi", example = "500.00")
    var amount: BigDecimal,

    @Schema(description = "To'lov sanasi", example = "2024-12-11T10:30:00")
    var date: LocalDateTime = LocalDateTime.now()
) : BaseDto()

@Schema(description = "Yangi to'lov yaratish DTO")
data class UserPaymentTransactionCreateDto(
    @Schema(description = "Foydalanuvchi ID", example = "1", required = true)
    var userId: Long,

    @Schema(description = "To'lov summasi", example = "500.00", required = true)
    var amount: BigDecimal
)

@Schema(description = "To'lov response DTO")
data class UserPaymentTransactionResponseDto(
    @Schema(description = "To'lov ID", example = "1")
    val id: Long,

    @Schema(description = "Foydalanuvchi ID", example = "1")
    val userId: Long,

    @Schema(description = "Username", example = "abbos123")
    val username: String,

    @Schema(description = "To'lov summasi", example = "500.00")
    val amount: BigDecimal,

    @Schema(description = "To'lov sanasi", example = "2024-12-11T10:30:00")
    val date: LocalDateTime
)


@Schema(description = "Sahifalangan javob DTO")
data class PageResponse<T>(
    @Schema(description = "Ma'lumotlar ro'yxati")
    val content: List<T>,

    @Schema(description = "Sahifa raqami", example = "0")
    val page: Int,

    @Schema(description = "Sahifa hajmi", example = "10")
    val size: Int,

    @Schema(description = "Jami elementlar soni", example = "100")
    val totalElements: Long,

    @Schema(description = "Jami sahifalar soni", example = "10")
    val totalPages: Int,

    @Schema(description = "Oxirgi sahifami?", example = "false")
    val last: Boolean
)