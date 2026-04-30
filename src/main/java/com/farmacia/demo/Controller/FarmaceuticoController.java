package com.farmacia.demo.Controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.farmacia.demo.Entity.Farmaceutico;
import com.farmacia.demo.Services.FarmaceuticoServices;

@RestController
@RequestMapping("/farmaceutico")
public class FarmaceuticoController {

    private final FarmaceuticoServices farmaceuticoService;

    public FarmaceuticoController(FarmaceuticoServices farmaceuticoService) {
        this.farmaceuticoService = farmaceuticoService;
    }

    @GetMapping("/")
    public ResponseEntity<List<Farmaceutico>> getAllFarmaceutico() {
        List<Farmaceutico> farmaceuticos = farmaceuticoService.getAllFarmaceutico();
        return ResponseEntity.ok(farmaceuticos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Farmaceutico> getFarmaceuticoById(@PathVariable Long id) {
        Farmaceutico farmaceutico = farmaceuticoService.getFarmaceuticoById(id);
        if (farmaceutico != null) {
            return ResponseEntity.ok(farmaceutico);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Farmaceutico> criarFarmaceutico(@RequestBody Farmaceutico farmaceutico) {
        Farmaceutico novoFarmaceutico = farmaceuticoService.saveFarmaceutico(farmaceutico);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoFarmaceutico);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Farmaceutico> alterarFarmaceutico(@PathVariable Long id, @RequestBody Farmaceutico farmaceutico) {
        Farmaceutico atualizado = farmaceuticoService.alteraFarmaceutico(id, farmaceutico);
        if (atualizado != null) {
            return ResponseEntity.ok(atualizado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFarmaceutico(@PathVariable Long id) {
        boolean deleted = farmaceuticoService.deleteFarmaceutico(id);
        if (deleted) {
            return ResponseEntity.ok().body("Farmacêutico apagado com sucesso!");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}