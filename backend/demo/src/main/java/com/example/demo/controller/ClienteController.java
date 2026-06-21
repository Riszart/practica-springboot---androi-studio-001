package com.example.demo.controller;

import com.example.demo.model.Cliente;
import com.example.demo.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public List<Cliente> listar(){
        return clienteService.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> obtener(@PathVariable Long id){
        Cliente cliente= clienteService.obtener(id);

        if (cliente == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(cliente);
    }

    @PostMapping
    public ResponseEntity<Cliente> guardar(@RequestBody Cliente c){
        return ResponseEntity.status(201).body(clienteService.guardar(c));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizar(
            @PathVariable Long id,
            @RequestBody Cliente c
    ){
        Cliente registrados = clienteService.obtener(id);

        if (registrados == null){
            return ResponseEntity.notFound().build();
        }

        registrados.setApellidos(c.getApellidos());
        registrados.setNombres(c.getNombres());
        registrados.setDni(c.getDni());
        registrados.setTelefono(c.getTelefono());
        registrados.setCorreo(c.getCorreo());

        clienteService.guardar(registrados);

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        Cliente registrado = clienteService.obtener(id);

        if (registrado == null){
            return  ResponseEntity.notFound().build();
        }

        clienteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
