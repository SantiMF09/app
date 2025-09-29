package com.example.mercado.app.repositories;

import org.springframework.data.repository.CrudRepository;

import com.example.mercado.app.entities.Producto;

public interface ProductoRepo extends CrudRepository<Producto, Long> {

}
