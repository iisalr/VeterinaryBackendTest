
package controller;

import java.util.List;
import model.EstablishmentTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import service.EstablishmentService;

/**
 *
 * @author Sebastián Velázquez Guillén
 */
@RestController
@RequestMapping("/establishments")
public class EstablishmentController {

    private final EstablishmentService establishmentService;

    @Autowired
    public EstablishmentController(EstablishmentService establishmentService) {
        this.establishmentService = establishmentService;
    }

    @GetMapping("/establishmentById")
    public EstablishmentTO getEstablishmentById(@RequestParam int id) {
        return establishmentService.getEstablishmentById(id);
    }

    @GetMapping("/allEstablishment")
    public List<EstablishmentTO> getAllEstablishments() {
        return establishmentService.getAllEstablishment();
    }

    @PutMapping("/updateEstablishment")
    public boolean updateEstablishment(@RequestBody EstablishmentTO establishment) {
        return establishmentService.updateEstablishment(establishment);
    }
}
