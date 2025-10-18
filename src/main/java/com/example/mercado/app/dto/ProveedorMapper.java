package com.example.mercado.app.dto;

import com.example.mercado.app.entities.Proveedor;

public class ProveedorMapper {

    public ProveedorDTO toDto(Proveedor entity) {
        if (entity == null) return null;
        return new ProveedorDTO(entity.getId(), entity.getNombre(), entity.getCodigo());
    }

    public Proveedor toEntity(ProveedorDTO dto) {
        if (dto == null) return null;
        Proveedor entity = new Proveedor();
        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        entity.setCodigo(dto.getCodigo());
        return entity;
    }

    public void updateEntityFromDto(ProveedorDTO dto, Proveedor entity) {
        if (dto == null || entity == null) return;
        entity.setNombre(dto.getNombre());
        entity.setCodigo(dto.getCodigo());
    }
}
