package com.uce.edu.pa2.as.infraestructure.repository;

import com.uce.edu.pa2.as.domain.model.Auditoria;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AuditarRepositoryImpl implements PanacheRepositoryBase<Auditoria,Long>{

}
