package com.uce.edu.pa2.as.application.service;

import java.time.LocalDateTime;
import java.util.List;

import com.uce.edu.pa2.as.domain.model.Auditoria;
import com.uce.edu.pa2.as.domain.model.Estado;
import com.uce.edu.pa2.as.infraestructure.repository.AuditarRepositoryImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AuditableService {
    @Inject
    private AuditarRepositoryImpl auditarRepositoryImpl;
    

    public void   guardar(String  clase,String metodo,String parametros,LocalDateTime fecha,Long tiempo,String estado){
        Auditoria auditoria = new Auditoria();
        auditoria.setClase(clase);
        auditoria.setMetodo(metodo);
        auditoria.setParametros(parametros);
        auditoria.setFecha(fecha);
        auditoria.setTiempoEjecucion(tiempo);
        auditoria.setEstado(estado);

        auditarRepositoryImpl.persist(auditoria);
    }
}
