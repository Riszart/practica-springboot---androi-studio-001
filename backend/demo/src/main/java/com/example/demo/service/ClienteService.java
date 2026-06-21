package com.example.demo.service;

import com.example.demo.model.Cliente;
import com.example.demo.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {
    @Autowired
    private ClienteRepository clienteRepository;

    public List<Cliente> listar(){
        return clienteRepository.findAll();
    }

    public Cliente guardar(Cliente c){
        return clienteRepository.save(c);
    }

    public Cliente obtener(Long id){
        return clienteRepository.findById(id).orElse(null);
    }

    public void eliminar(Long id){
        clienteRepository.deleteById(id);
    }
}
