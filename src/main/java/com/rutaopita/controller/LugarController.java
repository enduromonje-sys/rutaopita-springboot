package com.rutaopita.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.rutaopita.model.Lugar;
import com.rutaopita.service.LugarService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/lugares")
public class LugarController {

    private final LugarService lugarService;

    public LugarController(LugarService lugarService) {
        this.lugarService = lugarService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("lugares", lugarService.listar());
        return "lugares";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("lugar", new Lugar());
        return "formLugar";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {

        Lugar lugar = lugarService.buscarPorId(id);

        if (lugar == null) {
            return "redirect:/lugares";
        }

        model.addAttribute("lugar", lugar);
        return "formLugar";
    }

    @PostMapping("/guardar")
    public String guardar(
            @Valid @ModelAttribute("lugar") Lugar lugar,
            BindingResult resultado) {

        if (resultado.hasErrors()) {
            return "formLugar";
        }

        lugarService.guardar(lugar);

        return "redirect:/lugares";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {

        lugarService.eliminar(id);

        return "redirect:/lugares";
    }
}