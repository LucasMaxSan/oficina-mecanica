package br.com.oficina.api.controller;


import br.com.oficina.api.entity.Cliente;
import br.com.oficina.api.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
    private final ClienteService clienteService;
    public ClienteController(ClienteService clienteService) {

        this.clienteService = clienteService;
    }
    @PostMapping
    public Cliente cadastrar (@Valid @RequestBody Cliente cliente) {
        return clienteService.salvar(cliente);
    }
    @GetMapping
    public List<Cliente> listarTodos() {
        return clienteService.listarTodos();
    }
@GetMapping("/{id}")
    public Optional<Cliente> buscarPorId(@PathVariable Long id) {
        return clienteService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Optional<Cliente> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody Cliente cliente) {
        return clienteService.atualizar(id, cliente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> exclur(@PathVariable Long id) {

        if (clienteService.excluir(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
