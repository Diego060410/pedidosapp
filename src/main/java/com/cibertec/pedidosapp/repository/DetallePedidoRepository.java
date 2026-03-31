package com.cibertec.pedidosapp.repository;

import com.cibertec.pedidosapp.entity.DetallePedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DetallePedidoRepository extends JpaRepository<DetallePedido, Long> {
}