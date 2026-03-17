package org.example.service;
import org.example.model.Cliente;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ClienteService {

    private final List<Cliente> clientes = new ArrayList<>();

    public ClienteService(){
        clientes.add(new Cliente(1L,"Eduardo", "eduardo@teste", "16 999999999"));
        clientes.add(new Cliente(2L,"Eduardo O", "eduardoo@teste", "16 99999998"));
        clientes.add(new Cliente(3L,"Eduardo T", "eduardot@teste", "16 99999997"));
    }

    public List<Cliente> listarTodos() {
        return clientes;
    }

    public Cliente adicionar(Cliente cliente){
        Long novoId = (long) (clientes.size() + 1);
        cliente.setId(novoId);
        clientes.add(cliente);
        return cliente;
    }
}
