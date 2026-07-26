package com.lightclothing.sistema.repository;

import com.lightclothing.sistema.entity.TipoProducto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepositoryTipoProducto extends JpaRepository<TipoProducto, Long> {
}
