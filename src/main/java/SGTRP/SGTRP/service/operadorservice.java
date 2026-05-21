package SGTRP.SGTRP.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import SGTRP.SGTRP.modelo.operador;
import SGTRP.SGTRP.repository.operadorrepository;

@Service
public class operadorservice {

    @Autowired
    private operadorrepository repository;

    public List<operador> obtenerTodos() {
        return repository.findAll();
    }

    public operador guardar(operador operador) {
        return repository.save(operador);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
