package uz.pdp.transactionv.service

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import uz.pdp.transactionv.base.BaseRepo
import uz.pdp.transactionv.base.BaseServiceImpl
import uz.pdp.transactionv.dto.DepositRequestDto
import uz.pdp.transactionv.dto.UserCreateDto
import uz.pdp.transactionv.dto.UserDto
import uz.pdp.transactionv.dto.UserResponseDto
import uz.pdp.transactionv.exceptions.DuplicateResourceException
import uz.pdp.transactionv.mapper.UserMapper
import uz.pdp.transactionv.model.User
import uz.pdp.transactionv.model.UserPaymentTransaction
import uz.pdp.transactionv.repo.UserPaymentRepo
import uz.pdp.transactionv.repo.UserRepo

@Service
class UserService(
    repository: BaseRepo<User>,
    private val userRepo: UserRepo,
    private val userMapper: UserMapper,
    private val paymentRepo: UserPaymentRepo
) : BaseServiceImpl<User>(repository) {

    @Transactional
    fun create(dto: UserCreateDto): UserDto {
        if (userRepo.existsByUsername(dto.username)) {
            throw DuplicateResourceException("Username '${dto.username}' already exists")
        }

        val user = User(
            fullName = dto.fullName,
            username = dto.username,
            role = dto.role
        )
        val saved = super.create(user)
        return userMapper.toDto(saved)
    }

    @Transactional
    fun update(id: Long, dto: UserDto): UserResponseDto {
        val user = super.getById(id)
        user.fullName = dto.fullName
        user.username = dto.username
        user.role = dto.role
        val updated = super.update(id, user)
        return userMapper.toResponseDto(updated)
    }

    @Transactional(readOnly = true)
    fun getAllUsers(): List<UserDto> {
        return super.getAll().map { userMapper.toDto(it) }
    }

    fun deposit(userId: Long, dto: DepositRequestDto): UserDto {
        val user = super.getById(userId)
        user.balance = user.balance.add(dto.amount)

        val payment = UserPaymentTransaction(
            user = user,
            amount = dto.amount
        )
        paymentRepo.save(payment)

        val updated = super.update(userId, user)
        return userMapper.toDto(updated)
    }

    @Transactional(readOnly = true)
    fun getUserById(id: Long): UserResponseDto {
        val user = super.getById(id)
        return userMapper.toResponseDto(user)
    }
}