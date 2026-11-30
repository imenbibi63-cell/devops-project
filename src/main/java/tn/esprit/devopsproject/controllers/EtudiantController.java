package tn.esprit.devopsproject.controllers;

import org.springframework.web.bind.annotation.*;
import tn.esprit.devopsproject.entities.Etudiant;
import tn.esprit.devopsproject.services.IEtudiantService;

import java.util.List;

@RestController
@RequestMapping("/etudiants")
public class EtudiantController {

    private final IEtudiantService etudiantService;

    public EtudiantController(IEtudiantService etudiantService) {
        this.etudiantService = etudiantService;
    }

    @GetMapping
    public List<Etudiant> getAll() {
        return etudiantService.retrieveAllEtudiants();
    }

    @GetMapping("/{id}")
    public Etudiant getById(@PathVariable Long id) {
        return etudiantService.retrieveEtudiant(id);
    }

    @PostMapping
    public Etudiant add(@RequestBody Etudiant etudiant) {
        return etudiantService.addEtudiant(etudiant);
    }

    @PutMapping
    public Etudiant update(@RequestBody Etudiant etudiant) {
        return etudiantService.updateEtudiant(etudiant);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        etudiantService.removeEtudiant(id);
    }
}
