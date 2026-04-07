package com.eia.clubenanos.controller;

import com.eia.clubenanos.dto.PeleaRequest;
import com.eia.clubenanos.model.Pelea;
import com.eia.clubenanos.model.Peleador;
import com.eia.clubenanos.repository.PeleaRepository;
import com.eia.clubenanos.repository.PeleadorRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/peleas")
public class PeleaController {

    private final PeleaRepository peleaRepository;
    private final PeleadorRepository peleadorRepository;

    public PeleaController(PeleaRepository peleaRepository, PeleadorRepository peleadorRepository) {
        this.peleaRepository = peleaRepository;
        this.peleadorRepository = peleadorRepository;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('user', 'admin')")
    public List<Pelea> obtenerTodas() {
        return peleaRepository.findAll();
    }

    @PostMapping
    @PreAuthorize("hasRole('admin')")
    public Pelea crear(@RequestBody PeleaRequest request) {
        Peleador peleador1 = peleadorRepository.findById(request.getPeleador1Id()).orElseThrow();
        Peleador peleador2 = peleadorRepository.findById(request.getPeleador2Id()).orElseThrow();
        Peleador ganador = peleadorRepository.findById(request.getGanadorId()).orElseThrow();

        Pelea pelea = new Pelea();
        pelea.setPeleador1(peleador1);
        pelea.setPeleador2(peleador2);
        pelea.setGanador(ganador);
        pelea.setFecha(request.getFecha());
        pelea.setDescripcion(request.getDescripcion());

        return peleaRepository.save(pelea);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('admin')")
    public void eliminar(@PathVariable Long id) {
        peleaRepository.deleteById(id);
    }

    @PostMapping("/{id}/simular")
    @PreAuthorize("hasAnyRole('user', 'admin')")
    public Pelea simular(@PathVariable Long id) {
        Pelea pelea = peleaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pelea no encontrada"));

        Peleador p1 = pelea.getPeleador1();
        Peleador p2 = pelea.getPeleador2();

        double probabilidadP1 = (double) p1.getVictorias() / (p1.getVictorias() + p1.getDerrotas() + 1);

        Peleador ganador;
        Peleador perdedor;

        if (Math.random() < probabilidadP1) {
            ganador = p1;
            perdedor = p2;
        } else {
            ganador = p2;
            perdedor = p1;
        }

        pelea.setGanador(ganador);
        ganador.setVictorias(ganador.getVictorias() + 1);
        perdedor.setDerrotas(perdedor.getDerrotas() + 1);

        peleadorRepository.save(ganador);
        peleadorRepository.save(perdedor);

        return peleaRepository.save(pelea);
    }

    @GetMapping("/test")
    public String test(Authentication auth) {
        return auth.getName() + " -> " + auth.getAuthorities();
    }
}