package controller;

import java.util.List;
import model.DetailTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import service.DetailService;

/**
 *
 * @author Sebastián Velázquez Guillén
 */
@RestController
@RequestMapping("/details")
public class DetailController {

    private final DetailService detailService;

    public DetailController(DetailService detailService) {
        this.detailService = detailService;
    }

    @GetMapping("/allDetails")
    public List<DetailTO> getAllDetails() {
        return detailService.getAllDetails();
    }

    @GetMapping("/detailByCode")
    public DetailTO getDetailByCode(@RequestParam String detailCode) {
        return detailService.getDetailByCode(detailCode);
    }
    
    @GetMapping("/detailsByMaster")
    public List<DetailTO> getDetailsByMaster(@RequestParam String masterCode) {
        return detailService.getDetailsByMaster(masterCode);
    }
}
