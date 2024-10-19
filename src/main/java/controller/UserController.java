package controller;

import java.util.List;
import model.UserTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import service.UserService;

/**
 *
 * @author Sebastián Velázquez Guillén
 */
@RestController
@RequestMapping("/users")
public class UserController {
    
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/allUsers")
    public List<UserTO> getAllUsers() {
        return userService.getAllUsers();
    }
}
