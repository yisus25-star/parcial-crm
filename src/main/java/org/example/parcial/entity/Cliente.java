package org.example.parcial.entity;

import jakarta.persistence.*;
import lombok.Setter;
import org.example.parcial.entity.Contacto;
import org.example.parcial.entity.Oportunidad;

import java.util.List;

@Entity
@Table(name = "clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Column(nullable = false)
    private String nombre;

    @Setter
    @Column(unique = true)
    private String email;

    @Setter
    private String telefono;

    // Relación 1:N con Contacto
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL)
    private List<Contacto> contactos;

    // Relación 1:N con Oportunidad
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL)
    private List<Oportunidad> oportunidades;

    // Getters y Setters

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefono() {
        return telefono;
    }

    public List<Contacto> getContactos() {
        return contactos;
    }

    public void setContactos(List<Contacto> contactos) {
        this.contactos = contactos;
    }

    public List<Oportunidad> getOportunidades() {
        return oportunidades;
    }

    public void setOportunidades(List<Oportunidad> oportunidades) {
        this.oportunidades = oportunidades;
    }
}