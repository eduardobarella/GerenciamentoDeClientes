package com.barella.GerenciamentoDeClientes.Services;

import com.barella.GerenciamentoDeClientes.Models.ClienteModel;
import com.barella.GerenciamentoDeClientes.Repositories.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {
    @Autowired
    public ClienteRepository clienteRepository;

    public ClienteModel cadastrar(ClienteModel cliente) {
        return clienteRepository.save(cliente);
    }

    public ClienteModel buscar(Long id) {
        return clienteRepository.findById(id).orElse(null);
    }

    public List<ClienteModel> listar() {
        return clienteRepository.findAll();
    }

    public void deletar(Long id) {
        clienteRepository.deleteById(id);
    }

    public ClienteModel atualizar(ClienteModel cliente, Long id) {
        ClienteModel requeste = clienteRepository.findById(id).orElse(null);
        requeste.setNome(cliente.getNome());
        requeste.setEmail(cliente.getEmail());
        requeste.setTelefone(cliente.getTelefone());
        return clienteRepository.save(requeste);
    }


}
