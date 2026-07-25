package com.lightclothing.sistema.repository.impl;

import com.lightclothing.sistema.repository.RepositoryTipoProducto;
import org.springframework.stereotype.Repository;
import org.hibernate.SessionFactory;

@Repository
public class RepositoryTipoProductoImpl implements RepositoryTipoProducto {
    private SessionFactory sessionFactory;
}
