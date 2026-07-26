package com.lightclothing.sistema.repository;

import com.lightclothing.sistema.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepositoryUsuario extends JpaRepository<Usuario,Long> {

    Usuario findByEmailAndPassword(String email, String password);
}
