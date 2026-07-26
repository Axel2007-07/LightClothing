package com.lightclothing.sistema.controller;

import com.lightclothing.sistema.clasesAuxiliares.DatosLogin;
import com.lightclothing.sistema.entity.Usuario;
import com.lightclothing.sistema.exception.UsuarioInexistenteException;
import com.lightclothing.sistema.service.ServiceLogin;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class ControllerLogin {

    private ServiceLogin serviceLogin;

    @Autowired
    public ControllerLogin(ServiceLogin serviceLogin){
        this.serviceLogin = serviceLogin;
    }

    @GetMapping("/login")
    public ModelAndView login(){
        ModelMap modelMap = new ModelMap();
        modelMap.put("datosLogin", new DatosLogin());
        return new ModelAndView("login", modelMap);
    }

    @PostMapping("/validar-login")
    public ModelAndView validarLogin(@ModelAttribute("datosLogin") DatosLogin datosLogin, HttpSession session) {
        System.out.println("Email recibido: " + datosLogin.getEmail());
        System.out.println("Password recibido: " + datosLogin.getPassword());
        ModelMap modelMap = new ModelMap();
        try {
            Usuario usuario = serviceLogin.validarDatos(datosLogin);
            session.setAttribute("usuarioLogueado", usuario);
            session.setAttribute("usuarioId", usuario.getId());
        } catch (UsuarioInexistenteException e) {
            modelMap.put("error", e.getMessage());
            return new ModelAndView("login", modelMap);
        }
        return new ModelAndView("redirect:/home");
    }

    @GetMapping("/home")
    public ModelAndView home(HttpSession session){
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");
        ModelMap modelMap = new ModelMap();
        modelMap.put("usuario", usuario);
        return new ModelAndView("home", modelMap);
    }
}
