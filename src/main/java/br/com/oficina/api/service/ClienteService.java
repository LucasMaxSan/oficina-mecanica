package br.com.oficina.api.service;

import br.com.oficina.api.entity.Cliente;
import br.com.oficina.api.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }
    public Cliente salvar(Cliente cliente) {
        return  clienteRepository.save(cliente);
    }

    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }
    public Optional<Cliente> buscarPorId(Long id){
        return clienteRepository.findById(id);
    }

    public Optional<Cliente> atualizar(Long id, Cliente dadosAtualizados) {

        Optional<Cliente> clienteEncontrado = clienteRepository.findById(id);

        if (clienteEncontrado.isPresent()) {
            Cliente cliente = clienteEncontrado.get();

            cliente.setNomeCompleto(dadosAtualizados.getNomeCompleto());
            cliente.setTelefone(dadosAtualizados.getTelefone());
            cliente.setEndereco(dadosAtualizados.getEndereco());

            return  Optional.of(clienteRepository.save(cliente));

        }

        return Optional.empty();
    }
    public boolean excluir(Long id) {
        if (!clienteRepository.existsById(id)){
            return false;
        }
        clienteRepository.deleteById(id);
        return true;
    }
}
