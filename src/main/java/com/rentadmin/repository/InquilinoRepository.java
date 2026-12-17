package com.rentadmin.repository;

import com.rentadmin.entity.Inquilino;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InquilinoRepository extends JpaRepository<Inquilino, Long> {

    boolean existsByNumeroDocumento(String numeroDocumento);
}
