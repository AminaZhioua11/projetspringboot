package tn.esprit.aminazhioua4actuariat.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.aminazhioua4actuariat.entity.Agence;
import tn.esprit.aminazhioua4actuariat.repository.AgenceRepository;
import tn.esprit.aminazhioua4actuariat.entity.Employe;
import tn.esprit.aminazhioua4actuariat.repository.EmployeRepository;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class EmployeServiceImpl implements IEmployeService {

    private final EmployeRepository employeRepository;
    private final AgenceRepository agenceRepository;

    @Override
    public Employe ajouterEmploye(Employe employe) {
        employe.setIdEmploye(null);
        employe.setAgence(null);
        return employeRepository.save(employe);
    }

    @Override
    public Set<Employe> afficherEmployes() {
        return new HashSet<>(employeRepository.findAll());
    }

    @Override
    public Employe afficherEmploye(Long id) {
        return employeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Employe introuvable"
                ));
    }

    @Override
    public Employe modifierEmploye(Long id, Employe employe) {
        Employe existant = afficherEmploye(id);

        existant.setNom(employe.getNom());
        existant.setPrenom(employe.getPrenom());
        existant.setRole(employe.getRole());

        return employeRepository.save(existant);
    }

    @Override
    public void supprimerEmploye(Long id) {
        Employe employe = afficherEmploye(id);
        employeRepository.delete(employe);
    }

    @Override
    @Transactional
    public Employe desaffecterEmploye(Long idEmploye) {
        Employe employe = trouverEmployePourAffectation(idEmploye);
        employe.setAgence(null);
        return employe;
    }

    @Override
    @Transactional
    public Employe affecterEmploye(Long idEmploye, Long idAgence) {
        Employe employe = trouverEmployePourAffectation(idEmploye);
        if (employe.getAgence() != null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Désaffectez d’abord l’employé de son agence actuelle");
        }

        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Agence introuvable"));
        employe.setAgence(agence);
        return employe;
    }

    private Employe trouverEmployePourAffectation(Long idEmploye) {
        return employeRepository.findByIdEmploye(idEmploye)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employé introuvable"));
    }
}
