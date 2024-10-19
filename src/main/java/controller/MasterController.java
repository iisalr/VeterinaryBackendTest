package controller;

import java.util.List;
import model.MasterTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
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
    public List<MasterTO> getAllMasters() {
        return masterService.getAllMasters();
    }

    @GetMapping("/masterByCode")
    public MasterTO getMasterByCode(@RequestParam String masterCode) {
        return masterService.getMasterByCode(masterCode);
    }
}
