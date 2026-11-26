package tn.esprit.aminazhioua4actuariat.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.aminazhioua4actuariat.Services.IEquipementService;
import tn.esprit.aminazhioua4actuariat.entity.Equipement;

@RestController
@RequiredArgsConstructor
@RequestMapping("/equipement")
@Tag(name = "Gestion des équipements")
public class EquipementRestController {

    private final IEquipementService equipementService;

    @PostMapping("/ajouter")
    @Operation(summary = "Ajouter un équipement")
    public Equipement ajouter(@RequestBody Equipement equipement) {
        return equipementService.ajouterEquipement(equipement);
    }
}
