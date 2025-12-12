package uz.pdp.transactionv.base

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.repository.NoRepositoryBean

@NoRepositoryBean
interface BaseRepo<T : BaseModel> : JpaRepository<T, Long> {}