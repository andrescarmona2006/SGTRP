package SGTRP.SGTRP.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import SGTRP.SGTRP.modelo.actividad;
import SGTRP.SGTRP.repository.actividadrepository;

@Service
public class actividadservice {

    @Autowired
    private actividadrepository repository;

    public List<actividad> obtenerTodos() {
        return repository.findAll();
    }

    public actividad guardar(actividad actividad) {
        return repository.save(actividad);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
