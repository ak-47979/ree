package com.uce.edu.pa2.as.application.service;

import java.util.List;

import com.arjuna.ats.internal.arjuna.objectstore.jdbc.drivers.oracle_driver;
import com.uce.edu.pa2.as.domain.model.Investigador;
import com.uce.edu.pa2.as.domain.model.Proyecto;
import com.uce.edu.pa2.as.infraestructure.repository.ProyectoRepositoryImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProyectoService {
    @Inject
    private ProyectoRepositoryImpl impl;
    
    public void crear(Proyecto proyecto){
        this.impl.persist(proyecto);
    }

    public List<Proyecto> buscaTodo(){
        return this.impl.listAll();

    }
    public void eliminar(Integer Id){
        this.impl.deleteById(Id);
        }
    public Proyecto buscaProyecto(Integer Id){
        return this.impl.findById(Id);
    }
    public void actualizar(Proyecto proy, Integer id) {
        Proyecto proyecto = this.impl.findById(id);
        proyecto.setCodigo(proy.getCodigo());
        proyecto.setEstado(proy.getEstado());
        proyecto.setFechainicio(proy.getFechainicio());
        proyecto.setFechaFin(proy.getFechaFin());
        proyecto.setInvestigadores(proy.getInvestigadores());
        proyecto.setPresupuesto(proy.getPresupuesto());
        proyecto.setTitulo(proy.getTitulo());
        this.impl.persist(proyecto);
        
    }
    public Integer proyectosActivos(){
        return this.impl.proyectosActivos();
    }

    public Integer investifadoresproyectosActivos(){
        return this.impl.contarInvestigadoresEnProyectosActivos();
    }
}
