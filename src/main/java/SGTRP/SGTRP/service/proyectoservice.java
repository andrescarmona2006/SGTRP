package SGTRP.SGTRP.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import SGTRP.SGTRP.modelo.proyecto;
import SGTRP.SGTRP.repository.proyectorepository;

@Service
public class proyectoservice {

    @Autowired
    private proyectorepository repository;

    public List<proyecto> obtenerTodos() {
        return repository.findAll();
    }

    public proyecto guardar(proyecto proyecto) {
        return repository.save(proyecto);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
