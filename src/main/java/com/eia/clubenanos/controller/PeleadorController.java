package com.eia.clubenanos.controller;

import com.eia.clubenanos.model.Peleador;
import com.eia.clubenanos.repository.PeleadorRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/peleadores")
public class PeleadorController {

    private final PeleadorRepository peleadorRepository;

    public PeleadorController(PeleadorRepository peleadorRepository) {
        this.peleadorRepository = peleadorRepository;
    }

    @GetMapping
    public List<Peleador> obtenerTodos() {
        return peleadorRepository.findAll();
    }

    @PostMapping
    public Peleador crear(@RequestBody Peleador peleador) {
        return peleadorRepository.save(peleador);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        peleadorRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public Peleador actualizar(@PathVariable Long id, @RequestBody Peleador peleadorActualizado) {
        Peleador peleador = peleadorRepository.findById(id).orElseThrow();

        peleador.setNombre(peleadorActualizado.getNombre());
        peleador.setApodo(peleadorActualizado.getApodo());
        peleador.setHistoria(peleadorActualizado.getHistoria());
        peleador.setHabilidadEspecial(peleadorActualizado.getHabilidadEspecial());
        peleador.setVictorias(peleadorActualizado.getVictorias());
        peleador.setDerrotas(peleadorActualizado.getDerrotas());

        return peleadorRepository.save(peleador);
    }
}