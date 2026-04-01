package com.eia.clubenanos.controller;

import com.eia.clubenanos.dto.PeleaRequest;
import com.eia.clubenanos.model.Pelea;
import com.eia.clubenanos.model.Peleador;
import com.eia.clubenanos.repository.PeleaRepository;
import com.eia.clubenanos.repository.PeleadorRepository;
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
    public List<Pelea> obtenerTodas() {
        return peleaRepository.findAll();
    }

    @PostMapping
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
}