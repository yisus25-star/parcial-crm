package org.example.parcial.service;

import org.example.parcial.entity.Contacto;
import org.example.parcial.repository.ContactoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactoService {

    @Autowired
    private ContactoRepository contactoRepository;

    public Contacto crearContacto(Contacto contacto) {
        return contactoRepository.save(contacto);
    }

    public List<Contacto> listarContactos() {
        return contactoRepository.findAll();
    }
}