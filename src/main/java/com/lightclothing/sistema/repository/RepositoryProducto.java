package com.lightclothing.sistema.repository;

import com.lightclothing.sistema.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepositoryProducto extends JpaRepository<Producto, Long> {
}
