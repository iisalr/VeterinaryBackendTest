
package controller;

import java.util.List;
import model.MasterTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import service.MasterService;

/**
 *
 * @author Sebastián Velázquez Guillén
 */
@RestController
@RequestMapping("/masters")
public class MasterController {
    
    private final MasterService masterService;
    
    public MasterController(MasterService masterService) {
        this.masterService = masterService;
    }
    
    @GetMapping("/allMasters")
    public List<MasterTO> getAllAppointments() {
        return masterService.getAllMasters();
    }
}
