package com.evaluacion.service;

import com.evaluacion.model.Servicio;
import com.evaluacion.repository.ServicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServicioServiceImplent implements ServicioService {

    @Autowired
    private ServicioRepository servicioRepository;

    @Override
    public List<Servicio> listAll() {
        return servicioRepository.findAll();
    }

    @Override
    public Optional<Servicio> getById(Integer id) {
        return servicioRepository.findById(id);
    }

    @Override
    public Servicio save(Servicio servicio) {
        System.out.println("=== SERVICE SAVE - INICIO ===");
        System.out.println("Servicio recibido: " + servicio);
        
        // DEBUG DETALLADO
        if (servicio == null) {
            System.out.println("❌ ERROR: Servicio es NULL en el Service");
            throw new IllegalArgumentException("El servicio no puede ser nulo");
        }
        
        System.out.println("ID: " + servicio.getId());
        System.out.println("Nombre: " + servicio.getNombre());
        System.out.println("Descripción: " + servicio.getDescripcion());
        System.out.println("Duración: " + servicio.getDuracion());
        System.out.println("Precio: " + servicio.getPrecio());
        System.out.println("Citas: " + servicio.getCitas());
        
        // Asegurar que las citas sean null para evitar problemas
        servicio.setCitas(null);
        
        Servicio guardado = servicioRepository.save(servicio);
        System.out.println("✅ Servicio guardado con ID: " + guardado.getId());
        System.out.println("=== SERVICE SAVE - FIN ===");
        
        return guardado;
    }

    @Override
    public void delete(Integer id) {
        servicioRepository.deleteById(id);
    }
}