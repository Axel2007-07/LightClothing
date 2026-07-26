package com.lightclothing.sistema.repository;

import com.lightclothing.sistema.entity.Color;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepositoryColor extends JpaRepository<Color,Long> {
}
