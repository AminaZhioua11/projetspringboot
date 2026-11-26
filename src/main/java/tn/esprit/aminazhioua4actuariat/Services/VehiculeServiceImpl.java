package tn.esprit.aminazhioua4actuariat.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.aminazhioua4actuariat.entity.Agence;
import tn.esprit.aminazhioua4actuariat.entity.Equipement;
import tn.esprit.aminazhioua4actuariat.entity.Vehicule;
import tn.esprit.aminazhioua4actuariat.repository.AgenceRepository;
import tn.esprit.aminazhioua4actuariat.repository.EquipementRepository;
import tn.esprit.aminazhioua4actuariat.repository.VehiculeRepository;

import java.util.LinkedHashSet;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {

    private final VehiculeRepository vehiculeRepository;
    private final AgenceRepository agenceRepository;
    private final EquipementRepository equipementRepository;

    @Override
    public Vehicule ajouterVehicule(Vehicule vehicule) {
        vehicule.setIdVehicule(null);
        vehicule.setAgence(null);
        vehicule.setEquipements(new LinkedHashSet<>());
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule vehicule = trouverVehiculePourAffectation(idVehicule);
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Agence introuvable"));
        vehicule.setAgence(agence);
        return vehicule;
    }

    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = trouverVehiculePourAffectation(idVehicule);
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Équipement introuvable"));
        vehicule.getEquipements().add(equipement);
        return vehicule;
    }

    @Override
    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = trouverVehiculePourAffectation(idVehicule);
        vehicule.getEquipements().removeIf(equipement -> idEquipement.equals(equipement.getIdEquipement()));
        return vehicule;
    }

    private Vehicule trouverVehiculePourAffectation(Long idVehicule) {
        return vehiculeRepository.findByIdVehicule(idVehicule)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Véhicule introuvable"));
    }
}
