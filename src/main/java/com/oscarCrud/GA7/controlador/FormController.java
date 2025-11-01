package com.oscarCrud.GA7.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class FormController {

    @GetMapping({"/", "/formulario"})
    public String mostrarFormulario() {
        return "formulario";
    }

    // Ejemplo de GET (formulario con method="get" enviará aquí)
    @GetMapping("/procesar-get")
    public String procesarGet(@RequestParam(name = "nombre", required = false) String nombre,
                              Model model) {
        if (nombre == null || nombre.isEmpty()) {
            nombre = "Anónimo (GET)";
        }
        model.addAttribute("mensaje", "Recibido vía GET: " + nombre);
        return "resultado";
    }

    // Procesar POST
    @PostMapping("/procesar")
    public String procesarPost(HttpServletRequest request, Model model) {
        try {
            request.setCharacterEncoding("UTF-8");
        } catch (java.io.UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        String nombre = request.getParameter("nombre");
        String edad = request.getParameter("edad");
        if (nombre == null || nombre.isEmpty()) {
            nombre = "Anónimo (POST)";
        }
        String mensaje = "Recibido vía POST: " + nombre;
        if (edad != null && !edad.isEmpty()) {
            mensaje += " — Edad: " + edad;
        }
        model.addAttribute("mensaje", mensaje);
        return "resultado";
    }
}
