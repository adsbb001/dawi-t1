package com.cibertec.dawi_t1.repositories;

import com.cibertec.dawi_t1.entity.EmpleadoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IEmpleadoRepository extends JpaRepository<EmpleadoEntity,Long> {
}
