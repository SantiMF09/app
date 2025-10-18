package com.example.mercado.app.dto;

import com.example.mercado.app.entities.Producto;

public class ProductoMapper {

    public ProductoDTO toDto(Producto entity) {
        if (entity == null) return null;
        return new ProductoDTO(entity.getId(), entity.getNombre(), entity.getCodigo());
    }

    public Producto toEntity(ProductoDTO dto) {
        if (dto == null) return null;
        Producto entity = new Producto();
        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        entity.setCodigo(dto.getCodigo());
        return entity;
    }

    public void updateEntityFromDto(ProductoDTO dto, Producto entity) {
        if (dto == null || entity == null) return;
        entity.setNombre(dto.getNombre());
        entity.setCodigo(dto.getCodigo());
    }
}
