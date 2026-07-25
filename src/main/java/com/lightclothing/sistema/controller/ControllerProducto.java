package com.lightclothing.sistema.controller;

import com.lightclothing.sistema.service.ServiceColor;
import com.lightclothing.sistema.service.ServiceProducto;
import com.lightclothing.sistema.service.ServiceTipoProducto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/productos")
public class ControllerProducto {

    @Autowired
    private ServiceProducto productoService;

    @Autowired
    private ServiceTipoProducto serviceTipoProducto;

    @Autowired
    private ServiceColor serviceColor;

}
