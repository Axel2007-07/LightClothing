package com.lightclothing.sistema.service.impl;

import com.lightclothing.sistema.repository.RepositoryTipoProducto;
import com.lightclothing.sistema.service.ServiceTipoProducto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ServiceTipoProductoImpl implements ServiceTipoProducto {

    @Autowired
    private RepositoryTipoProducto repositoryTipoProducto;
}
