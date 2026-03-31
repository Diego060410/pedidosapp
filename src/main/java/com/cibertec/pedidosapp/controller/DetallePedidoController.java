package com.cibertec.pedidosapp.controller;

import com.cibertec.pedidosapp.entity.DetallePedido;
import com.cibertec.pedidosapp.service.DetallePedidoService;
import com.cibertec.pedidosapp.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/detalles")
public class DetallePedidoController {

    private final DetallePedidoService detallePedidoService;
    private final PedidoService pedidoService;

    public DetallePedidoController(DetallePedidoService detallePedidoService, PedidoService pedidoService) {
        this.detallePedidoService = detallePedidoService;
        this.pedidoService = pedidoService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("detalles", detallePedidoService.listarTodos());
        return "detalles/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("detalle", new DetallePedido());
        model.addAttribute("pedidos", pedidoService.listarTodos());
        return "detalles/form";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("detalle") DetallePedido detalle, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("pedidos", pedidoService.listarTodos());
            return "detalles/form";
        }
        detallePedidoService.guardar(detalle);
        return "redirect:/detalles";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("detalle", detallePedidoService.buscarPorId(id));
        model.addAttribute("pedidos", pedidoService.listarTodos());
        return "detalles/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        detallePedidoService.eliminar(id);
        return "redirect:/detalles";
    }
}