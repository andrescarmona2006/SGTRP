package SGTRP.SGTRP.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import SGTRP.SGTRP.modelo.lider;
import SGTRP.SGTRP.service.liderservice;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/lideres")
public class lidercontroller {

    @Autowired
    private liderservice service;

    @GetMapping
    public List<lider> listar() {
        return service.obtenerTodos();
    }

    @PostMapping
    public lider guardar(@RequestBody lider lider) {
        return service.guardar(lider);
    }

    @PutMapping("/{id}")
    public lider actualizar(@PathVariable Long id, @RequestBody lider lider) {
        lider.setId(id);
        return service.guardar(lider);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
