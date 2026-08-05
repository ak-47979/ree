package com.uce.edu.pa2.as.web.resource;

import java.util.List;
import com.uce.edu.pa2.as.application.service.ProyectoService;
import com.uce.edu.pa2.as.domain.model.Proyecto;

import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/proyecto")
public class ProyectoResource {
    @Inject
    private ProyectoService service;

    @POST
    @Path("/crear")
    public void crear(Proyecto investigador) {
        this.service.crear(investigador);
        ;
    }

    @PUT
    @Path("/actualizar/{id}")
    public void actualizar(Proyecto investigador, @PathParam("id") Integer Id) {
        this.service.actualizar(investigador, Id);
    }

    @DELETE
    @Path("/eliminar/{id}")
    public void eliminar(@PathParam("id") Integer id) {
        this.service.eliminar(id);
    }

    @GET
    @Path("/buscar/{id}")
    public Proyecto buscarporId(@PathParam("id") Integer id) {
        return this.service.buscaProyecto(id);
    }

    @GET
    @Path("/buscarTodos")
    public List<Proyecto> buscarnvestigadores() {
        return this.service.buscaTodo();
    }

    @GET
    @Path("/proyectosActivos")
    public Integer proyectosActivos() {
        return this.service.proyectosActivos();
    }

    @GET
    @Path("/investigadoresProyectosActivos")
    public Integer investigadoresProyectosActivos() {
        return this.service.investifadoresproyectosActivos();
    }
}
