package SGTRP.SGTRP.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;

@Entity
public class herramienta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @OneToMany(mappedBy = "herramienta")
    @JsonIgnore
    private List<herramientaActividad> herramientaActividades;

    public herramienta() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<herramientaActividad> getHerramientaActividades() {
        return herramientaActividades;
    }

    public void setHerramientaActividades(List<herramientaActividad> herramientaActividades) {
        this.herramientaActividades = herramientaActividades;
    }
}
