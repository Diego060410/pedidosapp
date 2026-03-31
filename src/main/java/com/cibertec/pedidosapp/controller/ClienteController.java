package com.cibertec.pedidosapp.controller;

import com.cibertec.pedidosapp.entity.Cliente;
import com.cibertec.pedidosapp.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService service;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("clientes", service.listar());
        return "clientes/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "clientes/form";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("cliente") Cliente cliente,
                          BindingResult result,
                          Model model) {

        if (result.hasErrors()) {
            return "clientes/form";
        }

        boolean existeCorreo = service.correoExiste(cliente.getCorreo());

        // NUEVO CLIENTE
        if (cliente.getId() == null && existeCorreo) {
            result.rejectValue("correo", "error.cliente", "Este correo ya está registrado");
            return "clientes/form";
        }

        // EDITAR CLIENTE
        if (cliente.getId() != null) {
            Cliente clienteActual = service.buscarPorId(cliente.getId()).orElse(null);

            if (clienteActual != null &&
                    !clienteActual.getCorreo().equals(cliente.getCorreo()) &&
                    existeCorreo) {

                result.rejectValue("correo", "error.cliente", "Este correo ya está registrado");
                return "clientes/form";
            }
        }

        service.guardar(cliente);
        return "redirect:/clientes";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("cliente", service.buscarPorId(id).orElse(new Cliente()));
        return "clientes/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "redirect:/clientes";
    }
}