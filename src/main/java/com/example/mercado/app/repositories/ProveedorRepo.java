package com.example.mercado.app.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.mercado.app.entities.Proveedor;

@Repository
public interface ProveedorRepo extends CrudRepository<Proveedor, Long> {
    
}
