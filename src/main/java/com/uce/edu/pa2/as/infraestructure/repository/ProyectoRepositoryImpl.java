package com.uce.edu.pa2.as.infraestructure.repository;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.uce.edu.pa2.as.domain.model.Estado;
import com.uce.edu.pa2.as.domain.model.Investigador;
import com.uce.edu.pa2.as.domain.model.Proyecto;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProyectoRepositoryImpl implements PanacheRepositoryBase<Proyecto,Integer>{
    
   public Integer proyectosActivos(){
        List<Proyecto> investigadores = listAll();
        List<Proyecto> investigadoActivo = new ArrayList<>();
        for (Proyecto investigador : investigadores) {
            if (investigador.getEstado().equals(Estado.ACTIVO)) {
                investigadoActivo.add(investigador);
            }
        }
        return investigadoActivo.size();
    }

    public Integer contarInvestigadoresEnProyectosActivos() {
    List<Proyecto> proyectos = listAll();
    Set<Investigador> investigadores = new HashSet<>();

    for (Proyecto proyecto : proyectos) {
        if (proyecto.getEstado().equals(Estado.ACTIVO)) {
            investigadores.addAll(proyecto.getInvestigadores());
        }
    }

    return investigadores.size();
    }

    
}
