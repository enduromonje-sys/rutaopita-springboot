package com.rutaopita.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.rutaopita.model.Usuario;
import com.rutaopita.service.UsuarioService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String listar(Model model) {

        model.addAttribute("usuarios", usuarioService.listar());

        return "usuarios";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {

        model.addAttribute("usuario", new Usuario());
        model.addAttribute("nombreAnterior", "");

        return "formUsuario";
    }

    @GetMapping("/editar/{nombre}")
    public String editar(
            @PathVariable String nombre,
            Model model) {

        Usuario usuario = usuarioService.buscarPorNombre(nombre);

        if (usuario == null) {
            return "redirect:/usuarios";
        }

        model.addAttribute("usuario", usuario);
        model.addAttribute("nombreAnterior", usuario.getNombre());

        return "formUsuario";
    }

    @PostMapping("/guardar")
    public String guardar(
            @Valid @ModelAttribute("usuario") Usuario usuario,
            BindingResult resultado,
            @RequestParam(required = false) String nombreAnterior,
            Model model) {

        if (resultado.hasErrors()) {

            model.addAttribute(
                    "nombreAnterior",
                    nombreAnterior
            );

            return "formUsuario";
        }

        if (nombreAnterior == null
                || nombreAnterior.isBlank()) {

            usuarioService.guardar(usuario);

        } else {

            usuarioService.actualizar(
                    nombreAnterior,
                    usuario
            );
        }

        return "redirect:/usuarios";
    }

    @GetMapping("/eliminar/{nombre}")
    public String eliminar(
            @PathVariable String nombre) {

        usuarioService.eliminar(nombre);

        return "redirect:/usuarios";
    }
}