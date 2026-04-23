package org.example.parcial.service;

import org.example.parcial.entity.Cliente;
import org.example.parcial.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public Cliente crearCliente(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }

    public Cliente obtenerCliente(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    public Cliente actualizarCliente(Long id, Cliente nuevo) {
        Cliente cliente = obtenerCliente(id);
        cliente.setNombre(nuevo.getNombre());
        cliente.setEmail(nuevo.getEmail());
        cliente.setTelefono(nuevo.getTelefono());
        return clienteRepository.save(cliente);
    }

    // 🔐 SOLO ADMIN
    public void eliminarCliente(Long id, String rol) {
        if (!rol.equals("ADMIN")) {
            throw new RuntimeException("No tiene permisos para eliminar");
        }
        clienteRepository.deleteById(id);
    }
}