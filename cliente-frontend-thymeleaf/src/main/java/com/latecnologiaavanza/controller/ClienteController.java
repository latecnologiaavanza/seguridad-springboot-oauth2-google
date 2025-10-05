package com.latecnologiaavanza.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.latecnologiaavanza.entities.Cliente;
import com.latecnologiaavanza.repository.ClienteRepository;

@Controller
public class ClienteController {

    private final ClienteRepository clienteRepository;

    public ClienteController(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @GetMapping("/clientes")
    public String listarClientes(Model model){
        List<Cliente> listaClientes = clienteRepository.findAll();
        model.addAttribute("clientes",listaClientes);
        return "clientes";
    }

    @GetMapping("/productos")
    public String listarProductos(Model model){
        return "productos";
    }

    @GetMapping("/auth")
    public Authentication authentication(Authentication authentication){
        return authentication;
    }

    @GetMapping("/")
    public String index(){
        return "index.html";
    }
}
