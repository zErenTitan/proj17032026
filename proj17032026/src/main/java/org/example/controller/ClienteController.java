package org.example.controller;

import org.example.model.Cliente;
import org.example.service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService){
        this.clienteService = clienteService;
    }

    @GetMapping
    public List<Cliente> ListarTodos(){
        return clienteService.listarTodos();
    }

    @PostMapping
    public Cliente adicionar(@RequestBody Cliente cliente){
        Cliente novoCliente = clienteService.adicionar(cliente);
        return novoCliente;
    }
}
