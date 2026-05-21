package SGTRP.SGTRP.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import SGTRP.SGTRP.modelo.lider;
import SGTRP.SGTRP.repository.liderrepository;

@Service
public class liderservice {

    @Autowired
    private liderrepository repository;

    public List<lider> obtenerTodos() {
        return repository.findAll();
    }

    public lider guardar(lider lider) {
        return repository.save(lider);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
