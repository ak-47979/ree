package com.uce.edu.pa2.as.domain.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.arjuna.ats.internal.jdbc.drivers.modifiers.list;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Table(name = "proyecto")
@Entity
public class Proyecto {
    @SequenceGenerator(name = "seq_investigador_gen", sequenceName = "seq_investigador", allocationSize = 1)
    @GeneratedValue(generator = "seq_investigador_gen", strategy = GenerationType.SEQUENCE)
    @Column(name = "pro_id")
    @Id
    private Integer id;
    @Column(name = "pro_codigo")
    private String codigo;
    @Column(name = "pro_titulo")
    private String titulo;
    @Column(name = "pro_presupuesto")
    private Double presupuesto;
    @Column(name = "pro_Fechainicio")
    private LocalDate Fechainicio;
    @Column(name = "pro_FechaFin")
    private LocalDate FechaFin;
    @Column(name = "inve_estado")
    private Estado estado;
    @ManyToMany(mappedBy = "proyectos")
    private List<Investigador> investigadores = new ArrayList<>();

    @Override
    public String toString() {
        return "Proyecto [id=" + id + ", codigo=" + codigo + ", titulo=" + titulo + ", presupuesto=" + presupuesto
                + ", Fechainicio=" + Fechainicio + ", FechaFin=" + FechaFin + "]";
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Double getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(Double presupuesto) {
        this.presupuesto = presupuesto;
    }

    public LocalDate getFechainicio() {
        return Fechainicio;
    }

    public void setFechainicio(LocalDate fechainicio) {
        Fechainicio = fechainicio;
    }

    public LocalDate getFechaFin() {
        return FechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        FechaFin = fechaFin;
    }

    public List<Investigador> getInvestigadores() {
        return investigadores;
    }

    public void setInvestigadores(List<Investigador> investigadores) {
        this.investigadores = investigadores;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }
}
