package com.backend.WHOLESALE_ORDER.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.backend.WHOLESALE_ORDER.model.Supplier;

@Repository
public interface SupplierRepo extends JpaRepository<Supplier, Long> {
    
}
