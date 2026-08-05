package com.uce.edu.pa2.as.domain.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Table(name = "investigador")
@Entity
public class Investigador {
    @SequenceGenerator(name = "seq_investigador_gen",sequenceName = "seq_investigador", allocationSize = 1)
    @GeneratedValue(generator = "seq_investigador_gen",strategy = GenerationType.SEQUENCE)
    @Column(name = "inve_id")
    @Id
    private Integer id;
    @Column(name = "inve_cedula")
    private String cedula;
    @Column(name = "inve_nombre")
    private String nombre;
    @Column(name = "inve_especialidad")
    private String especialidad;
    @Column(name = "inve_experiencia")
    private Integer anioExperiencia;
   
    @ManyToMany
    @JoinTable(name="investigador_proyecto",
        joinColumns = @JoinColumn(name = "inve_id"),
        inverseJoinColumns = @JoinColumn(name="pro_id"))
    private List<Proyecto> proyectos = new ArrayList<>();
    
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getCedula() {
        return cedula;
    }
    public void setCedula(String cedula) {
        this.cedula = cedula;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getEspecialidad() {
        return especialidad;
    }
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    public Integer getAnioExperiencia() {
        return anioExperiencia;
    }
    public void setAnioExperiencia(Integer anioExperiencia) {
        this.anioExperiencia = anioExperiencia;
    }
    @Override
    public String toString() {
        return "Investigador [id=" + id + ", cedula=" + cedula + ", nombre=" + nombre + ", especialidad=" + especialidad
                + ", anioExperiencia=" + anioExperiencia + "]";
    }
    public List<Proyecto> getProyectos() {
        return proyectos;
    }
    public void setProyectos(List<Proyecto> proyectos) {
        this.proyectos = proyectos;
    }

}
