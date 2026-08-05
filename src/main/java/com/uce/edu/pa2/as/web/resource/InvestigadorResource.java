package com.uce.edu.pa2.as.web.resource;

import java.util.List;

import com.uce.edu.pa2.as.application.service.InvestigadorService;
import com.uce.edu.pa2.as.domain.model.Investigador;

import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.QueryParam;

@Path("/investigador")
public class InvestigadorResource {

    @Inject
    private InvestigadorService service;

    @POST
    @Path("/crear")
    public void crear(Investigador investigador) {
        this.service.crear(investigador);
    }

    @PUT
    @Path("/actualizar/{id}")
    public void actualizar(Investigador investigador, @PathParam("id") Integer Id) {
        this.service.actualizar(investigador, Id);
        ;
    }

    @DELETE
    @Path("/eliminar/{id}")
    public void eliminar(@PathParam("id") Integer id) {
        this.service.eliminar(id);
    }

    @GET
    @Path("/buscar/{id}")
    public Investigador buscarporId(@PathParam("id") Integer id) {
        return this.service.buscarporId(id);
    }

    @GET
    @Path("/buscarTodos")
    public List<Investigador> buscarnvestigadores() {
        return this.service.buscarporTodos();
    }

    @GET
    @Path("/buscarPorEspecialidadPresupuesto")
    public List<Investigador> buscarPorEspecialidadPresupuesto(
            @QueryParam("especialidad") String especialidad,
            @QueryParam("presupuesto") Double presupuesto) {

        return this.service.buscarporEspecialidadPresupuesto(especialidad, presupuesto);
    }

    @GET
    @Path("/buscarPorEspecialidad")
    public List<Investigador> buscarInvestigadores(
            @QueryParam("especialidad") String especialidad) {

        return this.service.buscarInvestigadores(especialidad);
    }

    
}
