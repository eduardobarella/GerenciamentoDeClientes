package com.barella.GerenciamentoDeClientes.Controllers;

import com.barella.GerenciamentoDeClientes.Models.ClienteModel;
import com.barella.GerenciamentoDeClientes.Services.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RequestMapping("/clientes")
@RestController
public class ClienteController {
    @Autowired
    private ClienteService  clienteService;
    @GetMapping
    public ResponseEntity<List<ClienteModel>> listar() {
        List<ClienteModel> requeste = clienteService.listar();
        return ResponseEntity.ok().body(requeste);
    }
    @GetMapping(path = "/{id}")
    public ResponseEntity<ClienteModel> buscar(@PathVariable Long id) {
        ClienteModel requeste = clienteService.buscar(id);
        return ResponseEntity.ok().body(requeste);
    }
    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        clienteService.deletar(id);
        return ResponseEntity.noContent().build();
    }
    @PostMapping
    public ResponseEntity<ClienteModel> salvar(@RequestBody ClienteModel cliente) {
        ClienteModel requeste = clienteService.cadastrar(cliente);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(requeste.getId())
                .toUri();
        return ResponseEntity.created(uri).build();
    }
    @PutMapping(path = "/{id}")
    public ResponseEntity<ClienteModel> atualizar(@RequestBody ClienteModel cliente, @PathVariable Long id) {
        ClienteModel requeste = clienteService.atualizar(cliente, id);
        return ResponseEntity.ok().body(requeste);
    }


}
