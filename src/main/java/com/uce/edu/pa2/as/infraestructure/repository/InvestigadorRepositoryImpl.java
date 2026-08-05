package com.uce.edu.pa2.as.infraestructure.repository;

import java.util.ArrayList;
import java.util.List;

import com.uce.edu.pa2.as.domain.model.Estado;
import com.uce.edu.pa2.as.domain.model.Investigador;
import com.uce.edu.pa2.as.domain.model.Proyecto;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class InvestigadorRepositoryImpl implements PanacheRepositoryBase<Investigador,Integer> {

    public List<Investigador> buscarPorEspecialidadYPresupuesto(String especialidad, Double presupuesto) {
    return find(
        "SELECT DISTINCT i FROM Investigador i JOIN i.proyectos p " +
        "WHERE i.especialidad = ?1 AND p.presupuesto > ?2",
        especialidad,
        presupuesto
    ).list();
}
    public List<Investigador> buscarInvestigadores(String especialidad) {

    List<Investigador> investigadores = listAll();
    List<Investigador> resultado = new ArrayList<>();

    for (Investigador i : investigadores) {

        if (i.getEspecialidad().equalsIgnoreCase(especialidad)) {

            for (Proyecto p : i.getProyectos()) {

                if (p.getPresupuesto() > 50000) {
                    resultado.add(i);
                    break; // evita agregar el mismo investigador varias veces
                }
            }
        }
    }

    return resultado;
}

   public Double presupuestoTotal(String cedula) {

    List<Investigador> investigadores = listAll();

    for (Investigador investigador : investigadores) {

        if (investigador.getCedula().equals(cedula)) {

            Double total = 0.0;

            for (Proyecto proyecto : investigador.getProyectos()) {
                total += proyecto.getPresupuesto();
            }

            return total;
        }
    }

    return 0.0;
}
}
