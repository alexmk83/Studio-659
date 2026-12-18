package com.example.msmagazzino.Controller;
import com.example.msmagazzino.entity.Strumento;
import com.example.msmagazzino.repository.MagazzinoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/strumento")
@CrossOrigin()


public class MagazzinoController {

    private final MagazzinoRepository magazzinoRepository;
    public MagazzinoController(MagazzinoRepository magazzinoRepository) {
        this.magazzinoRepository = magazzinoRepository;
    }

    @GetMapping
    public List<Strumento> getTuttiGliStrumenti() {
        return magazzinoRepository.findAll();
    }


    @GetMapping("/{id}")
    public ResponseEntity<Strumento> getStrumentoById(@PathVariable Long id) {
        return magazzinoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @GetMapping("/disponibili")
    public List<Strumento> getStrumentiDisponibili(){
        return magazzinoRepository.findByDisponibileTrue();
    }

    @GetMapping("/categoria/{categoria}")
        public List<Strumento>  getStrumentiCategoria(@PathVariable String categoria){
        return magazzinoRepository.findByCategoria(categoria);
    }

    @GetMapping


    @PostMapping
    public ResponseEntity<Strumento> creaStrumento(@RequestBody Strumento nuovoStrumento) {
        Strumento salvato = magazzinoRepository.save(nuovoStrumento);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvato);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminaStrumento(@PathVariable Long id) {
        if (!magazzinoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        magazzinoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
