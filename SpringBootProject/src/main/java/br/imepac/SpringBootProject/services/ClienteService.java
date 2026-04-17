package br.imepac.SpringBootProject.services;

import br.imepac.SpringBootProject.entities.Cliente;
import br.imepac.SpringBootProject.repositories.ClienteRepository;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class ClienteService {
    private ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente createCliente(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public List<Cliente> getAllClientes() {
        return clienteRepository.findAll();
    }

    public Cliente getClienteById(long id) {
        return clienteRepository.findById(id)
        .orElse(null);
    }

    public Cliente updateCliente(Long id, Cliente clienteUpdated) {
        Cliente cliente = getClienteById(id);
        cliente.setNome(clienteUpdated.getNome());
        cliente.setEmail(clienteUpdated.getEmail());
        return clienteRepository.save(cliente);
    }

    public void deleteCliente(Long id) {
        Cliente cliente = getClienteById(id);
        clienteRepository.delete(cliente);
    }


}
