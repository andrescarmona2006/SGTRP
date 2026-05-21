package SGTRP.SGTRP.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import SGTRP.SGTRP.modelo.herramienta;
import SGTRP.SGTRP.repository.herramientarepository;

@Service
public class herramientaservice {

    @Autowired
    private herramientarepository repository;

    public List<herramienta> obtenerTodos() {
        return repository.findAll();
    }

    public herramienta guardar(herramienta herramienta) {
        return repository.save(herramienta);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
