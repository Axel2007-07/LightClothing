package com.lightclothing.sistema.clasesAuxiliares;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatosRegistro {

    private String email;
    private String password;
    private String rePassword;
    private String nombre;
}
