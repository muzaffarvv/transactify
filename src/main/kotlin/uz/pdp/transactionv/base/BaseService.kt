package uz.pdp.transactionv.base

interface BaseService<T : BaseModel> {

    fun create(entity: T): T

    fun getById(id: Long): T

    fun getAll(): List<T>

    fun update(id: Long, entity: T): T

    fun delete(id: Long)
}