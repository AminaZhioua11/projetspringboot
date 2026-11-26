package tn.esprit.aminazhioua4actuariat.repository;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import tn.esprit.aminazhioua4actuariat.entity.Employe;

import java.util.Optional;

public interface EmployeRepository extends JpaRepository<Employe, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Employe> findByIdEmploye(Long idEmploye);
}
