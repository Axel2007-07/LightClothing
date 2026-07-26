package com.lightclothing.sistema.service;

import com.lightclothing.sistema.clasesAuxiliares.DatosLogin;
import com.lightclothing.sistema.entity.Usuario;
import com.lightclothing.sistema.exception.UsuarioInexistenteException;

public interface ServiceLogin {
    Usuario validarDatos(DatosLogin datosLogin) throws UsuarioInexistenteException;
}
