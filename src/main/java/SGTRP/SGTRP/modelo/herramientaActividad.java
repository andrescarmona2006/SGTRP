package SGTRP.SGTRP.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class herramientaActividad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer cantidadUtilizada;

    @ManyToOne
    @JoinColumn(name = "herramienta_id")
    private herramienta herramienta;

    @ManyToOne
    @JoinColumn(name = "actividad_id")
    private actividad actividad;

    public herramientaActividad() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getCantidadUtilizada() {
        return cantidadUtilizada;
    }

    public void setCantidadUtilizada(Integer cantidadUtilizada) {
        this.cantidadUtilizada = cantidadUtilizada;
    }

    public herramienta getHerramienta() {
        return herramienta;
    }

    public void setHerramienta(herramienta herramienta) {
        this.herramienta = herramienta;
    }

    public actividad getActividad() {
        return actividad;
    }

    public void setActividad(actividad actividad) {
        this.actividad = actividad;
    }
}
