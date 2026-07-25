package com.lightclothing.sistema.repository.impl;

import com.lightclothing.sistema.repository.RepositoryProducto;
import org.springframework.stereotype.Repository;
import org.hibernate.SessionFactory;

@Repository
public class RepositoryProductoImpl implements RepositoryProducto {

    private SessionFactory sessionFactory;
}
