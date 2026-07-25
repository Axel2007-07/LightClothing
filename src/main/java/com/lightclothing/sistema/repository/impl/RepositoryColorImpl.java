package com.lightclothing.sistema.repository.impl;

import com.lightclothing.sistema.repository.RepositoryColor;
import org.springframework.stereotype.Repository;
import org.hibernate.SessionFactory;

@Repository
public class RepositoryColorImpl implements RepositoryColor {

    private SessionFactory sessionFactory;
}
