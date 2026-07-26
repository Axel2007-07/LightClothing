package com.lightclothing.sistema.service.impl;

import com.lightclothing.sistema.clasesAuxiliares.DatosLogin;
import com.lightclothing.sistema.entity.Usuario;
import com.lightclothing.sistema.exception.UsuarioInexistenteException;
import com.lightclothing.sistema.repository.RepositoryUsuario;
import com.lightclothing.sistema.service.ServiceLogin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ServiceLoginImpl implements ServiceLogin {

    private RepositoryUsuario repositoryUsuario;

    @Autowired
    public ServiceLoginImpl(RepositoryUsuario repositoryUsuario){
        this.repositoryUsuario = repositoryUsuario;
    }

    @Override
    public Usuario validarDatos(DatosLogin datosLogin) throws UsuarioInexistenteException {
        if (datosLogin.getEmail() == null || datosLogin.getPassword() == null){
            throw new UsuarioInexistenteException("Los datos de acceso no pueden estar vacios");
        }
        Usuario usuario = repositoryUsuario.findByEmailAndPassword(datosLogin.getEmail(), datosLogin.getPassword());

        if (usuario == null){
            throw new UsuarioInexistenteException("No se encontro usuarios con esos datos");
        }
        return usuario;
    }
}
