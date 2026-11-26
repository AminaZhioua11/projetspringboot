package tn.esprit.aminazhioua4actuariat.repository;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import tn.esprit.aminazhioua4actuariat.entity.Vehicule;

import java.util.Optional;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Vehicule> findByIdVehicule(Long idVehicule);
}
