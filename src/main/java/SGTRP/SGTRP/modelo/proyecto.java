package SGTRP.SGTRP.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;

@Entity
public class proyecto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @ManyToOne
    @JoinColumn(name = "lider_id")
    private lider lider;

    @OneToMany(mappedBy = "proyecto")
    @JsonIgnore
    private List<operador> operadores;

    public proyecto() {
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

    public lider getLider() {
        return lider;
    }

    public void setLider(lider lider) {
        this.lider = lider;
    }

    public List<operador> getOperadores() {
        return operadores;
    }

    public void setOperadores(List<operador> operadores) {
        this.operadores = operadores;
    }
}
