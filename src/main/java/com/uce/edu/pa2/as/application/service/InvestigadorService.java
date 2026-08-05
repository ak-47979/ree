package com.uce.edu.pa2.as.application.service;

import java.util.ArrayList;
import java.util.List;

import com.uce.edu.pa2.as.domain.model.Investigador;
import com.uce.edu.pa2.as.infraestructure.repository.InvestigadorRepositoryImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class InvestigadorService {
    @Inject
    private InvestigadorRepositoryImpl impl;

    public void crear(Investigador investigador) {
        this.impl.persist(investigador);
    }

    public void actualizar(Investigador investigador, Integer id) {
        Investigador inve = this.impl.findById(id);
        inve.setNombre(investigador.getNombre());
        inve.setCedula(investigador.getCedula());
        inve.setAnioExperiencia(investigador.getAnioExperiencia());
        inve.setEspecialidad(investigador.getEspecialidad());
        inve.setProyectos(investigador.getProyectos());
    }

    public void eliminar(Integer Id) {
        this.impl.deleteById(Id);
    }

    public Investigador buscarporId(Integer id) {
        return this.impl.findById(id);
    }

    public List<Investigador> buscarporTodos() {
        return this.impl.findAll().list();
    }

    public List<Investigador> buscarporEspecialidadPresupuesto(String especialidad, Double presupuesto){
        return this.impl.buscarPorEspecialidadYPresupuesto(especialidad, presupuesto);
    }

    public List<Investigador> buscarInvestigadores(String especialidad) {
        return this.impl.buscarInvestigadores(especialidad);
    }
}
