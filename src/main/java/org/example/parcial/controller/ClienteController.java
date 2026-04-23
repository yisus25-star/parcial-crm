package org.example.parcial.controller;

import org.example.parcial.dto.ClienteDTO;
import org.example.parcial.entity.Cliente;
import org.example.parcial.security.JwtUtil;
import org.example.parcial.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService service;

    @Autowired
    private JwtUtil jwtUtil;

    // ✅ Crear cliente
    @PostMapping
    public ResponseEntity<Cliente> crear(@Valid @RequestBody ClienteDTO dto) {

        Cliente cliente = new Cliente();
        cliente.setNombre(dto.getNombre());
        cliente.setEmail(dto.getEmail());
        cliente.setTelefono(dto.getTelefono());

        return ResponseEntity.status(201).body(service.crearCliente(cliente));
    }

    // ✅ Obtener cliente por ID
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerCliente(id));
    }

    // ✅ Listar clientes
    @GetMapping
    public ResponseEntity<List<Cliente>> listar() {
        return ResponseEntity.ok(service.listarClientes());
    }

    // ✅ Actualizar cliente
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizar(@PathVariable Long id,
                                              @Valid @RequestBody ClienteDTO dto) {

        Cliente cliente = new Cliente();
        cliente.setNombre(dto.getNombre());
        cliente.setEmail(dto.getEmail());
        cliente.setTelefono(dto.getTelefono());

        return ResponseEntity.ok(service.actualizarCliente(id, cliente));
    }

    // ✅ DELETE con rol REAL desde JWT (esto te da el 5)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id,
                                         @RequestHeader("Authorization") String header) {

        // Extraer token
        String token = header.substring(7);

        // Obtener rol desde JWT
        String rol = jwtUtil.obtenerRol(token);

        service.eliminarCliente(id, rol);

        return ResponseEntity.noContent().build();
    }
}