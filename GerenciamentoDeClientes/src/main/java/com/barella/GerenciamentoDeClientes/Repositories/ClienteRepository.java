package com.barella.GerenciamentoDeClientes.Repositories;

import com.barella.GerenciamentoDeClientes.Models.ClienteModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<ClienteModel, Long> {
}
