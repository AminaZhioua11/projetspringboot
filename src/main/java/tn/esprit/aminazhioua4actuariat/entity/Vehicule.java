package tn.esprit.aminazhioua4actuariat.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.aminazhioua4actuariat.enums.CategorieVehicule;
import tn.esprit.aminazhioua4actuariat.enums.StatutVehicule;

import java.math.BigDecimal;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Vehicule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idVehicule;

    private String immatriculation;
    private String marque;
    private String modele;

    @Enumerated(EnumType.STRING)
    private CategorieVehicule categorie;

    private BigDecimal tarifJournalier;

    @Enumerated(EnumType.STRING)
    private StatutVehicule statut;

    @ManyToOne
    @JsonIgnoreProperties({"employes", "vehicules"})
    private Agence agence;

    @OneToMany(mappedBy = "vehicule")
    @JsonIgnoreProperties("vehicule")
    private Set<Maintenance> maintenances;


    @ManyToMany
    @JoinTable(name = "vehicule_equipement",
            joinColumns = @JoinColumn(name = "vehicule_id"),
            inverseJoinColumns = @JoinColumn(name = "equipement_id"))
    private Set<Equipement> equipements = new LinkedHashSet<>();


    @OneToMany(mappedBy = "vehicule")
    @JsonIgnoreProperties({"vehicule", "client", "contrat"})
    private Set<Reservation> reservations;

}
