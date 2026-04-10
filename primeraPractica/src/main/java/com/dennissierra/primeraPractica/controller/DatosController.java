package com.dennissierra.primeraPractica.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DatosController {

    @GetMapping("/datos")
    public String mostrarDatos(Model model) {
        model.addAttribute("Nombre", "Dennis Yared");
        model.addAttribute("Apellido", "Sierra Perez");
        model.addAttribute("Edad", 17);

        return "datos";
    }
}
