package uz.pdp.transactionv.base

import org.springframework.data.repository.findByIdOrNull
import uz.pdp.transactionv.exceptions.ResourceNotFoundException

abstract class BaseServiceImpl<T : BaseModel>(
    private val repository: BaseRepo<T>
) : BaseService<T> {
    
    override fun create(entity: T): T {
        return repository.save(entity)
    }
    
    override fun getById(id: Long): T {
        return repository.findByIdOrNull(id) 
            ?: throw ResourceNotFoundException("Entity with id $id not found")
    }
    
    override fun getAll(): List<T> {
        return repository.findAll()
    }
    
    override fun update(id: Long, entity: T): T {
        if (!repository.existsById(id)) {
            throw ResourceNotFoundException("Entity with id $id not found")
        }
        entity.id = id
        return repository.save(entity)
    }
    
    override fun delete(id: Long) {
        if (!repository.existsById(id)) {
            throw ResourceNotFoundException("Entity with id $id not found")
        }
        repository.deleteById(id)
    }
}