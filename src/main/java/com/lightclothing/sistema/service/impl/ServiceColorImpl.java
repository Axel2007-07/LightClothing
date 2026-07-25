package com.lightclothing.sistema.service.impl;

import com.lightclothing.sistema.repository.RepositoryColor;
import com.lightclothing.sistema.service.ServiceColor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ServiceColorImpl implements ServiceColor {

    @Autowired
    private RepositoryColor repositoryColor;
}
