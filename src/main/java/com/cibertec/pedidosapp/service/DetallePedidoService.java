package com.cibertec.pedidosapp.service;

import com.cibertec.pedidosapp.entity.DetallePedido;
import com.cibertec.pedidosapp.repository.DetallePedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetallePedidoService {

    private final DetallePedidoRepository detallePedidoRepository;

    public DetallePedidoService(DetallePedidoRepository detallePedidoRepository) {
        this.detallePedidoRepository = detallePedidoRepository;
    }

    public List<DetallePedido> listarTodos() {
        return detallePedidoRepository.findAll();
    }

    public DetallePedido guardar(DetallePedido detallePedido) {
        return detallePedidoRepository.save(detallePedido);
    }

    public DetallePedido buscarPorId(Long id) {
        return detallePedidoRepository.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        detallePedidoRepository.deleteById(id);
    }
}