package uz.pdp.transactionv.base

import java.io.Serializable

abstract class BaseDto : Serializable {
    var id: Long? = null
}

interface DtoMapper<E, D : BaseDto> {
    fun toDto(entity: E): D
    fun toEntity(dto: D): E
    fun toDtoList(entities: List<E>): List<D> = entities.map { toDto(it) }
    fun toEntityList(dtos: List<D>): List<E> = dtos.map { toEntity(it) }
}