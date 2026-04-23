package org.example.parcial.service;

import org.example.parcial.entity.Oportunidad;
import org.example.parcial.repository.OportunidadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OportunidadService {

    @Autowired
    private OportunidadRepository oportunidadRepository;

    public Oportunidad crearOportunidad(Oportunidad oportunidad) {
        return oportunidadRepository.save(oportunidad);
    }

    public List<Oportunidad> listarOportunidades() {
        return oportunidadRepository.findAll();
    }
}
