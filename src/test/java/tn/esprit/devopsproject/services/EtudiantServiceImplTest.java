package tn.esprit.devopsproject.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.devopsproject.entities.Etudiant;
import tn.esprit.devopsproject.repositories.EtudiantRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EtudiantServiceImplTest {

    @Mock
    EtudiantRepository etudiantRepository;

    @InjectMocks
    EtudiantServiceImpl etudiantService;

    @Test
    void testRetrieveAllEtudiants() {
        when(etudiantRepository.findAll()).thenReturn(List.of(
                new Etudiant(1L, "Ben Ali", "Imen", "imen@esprit.tn"),
                new Etudiant(2L, "Trabelsi", "Sami", "sami@esprit.tn")));

        List<Etudiant> result = etudiantService.retrieveAllEtudiants();

        assertEquals(2, result.size());
        verify(etudiantRepository).findAll();
    }

    @Test
    void testRetrieveEtudiant() {
        Etudiant e = new Etudiant(1L, "Ben Ali", "Imen", "imen@esprit.tn");
        when(etudiantRepository.findById(1L)).thenReturn(Optional.of(e));

        Etudiant result = etudiantService.retrieveEtudiant(1L);

        assertNotNull(result);
        assertEquals("Imen", result.getPrenom());
    }

    @Test
    void testRetrieveEtudiantNotFound() {
        when(etudiantRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(etudiantService.retrieveEtudiant(99L));
    }

    @Test
    void testAddEtudiant() {
        Etudiant e = new Etudiant(null, "Ben Ali", "Imen", "imen@esprit.tn");
        when(etudiantRepository.save(e)).thenReturn(new Etudiant(1L, "Ben Ali", "Imen", "imen@esprit.tn"));

        Etudiant result = etudiantService.addEtudiant(e);

        assertEquals(1L, result.getId());
        verify(etudiantRepository).save(e);
    }

    @Test
    void testUpdateEtudiant() {
        Etudiant e = new Etudiant(1L, "Ben Ali", "Imen", "nouveau@esprit.tn");
        when(etudiantRepository.save(e)).thenReturn(e);

        Etudiant result = etudiantService.updateEtudiant(e);

        assertEquals("nouveau@esprit.tn", result.getEmail());
    }

    @Test
    void testRemoveEtudiant() {
        etudiantService.removeEtudiant(1L);

        verify(etudiantRepository, times(1)).deleteById(1L);
    }
}
