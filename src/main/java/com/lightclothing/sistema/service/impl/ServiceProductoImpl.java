package com.lightclothing.sistema.service.impl;

import com.lightclothing.sistema.repository.RepositoryProducto;
import com.lightclothing.sistema.service.ServiceProducto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ServiceProductoImpl implements ServiceProducto {

    @Autowired
    private RepositoryProducto productoRepository;
}
