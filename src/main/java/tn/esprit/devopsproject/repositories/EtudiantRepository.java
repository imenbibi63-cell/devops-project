package tn.esprit.devopsproject.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.devopsproject.entities.Etudiant;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
}
