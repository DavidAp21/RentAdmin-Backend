package com.rentadmin.repository;

import com.rentadmin.entity.Local;
import com.rentadmin.enums.EstadoLocal;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LocalRepository extends JpaRepository<Local, Long> {

    boolean existsByCodigo(String codigo);

    List<Local> findByEstado(EstadoLocal estado);

    long countByEstado(EstadoLocal estado);
}

