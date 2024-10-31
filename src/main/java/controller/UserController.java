package controller;

import configuration.JwtUtil;
import java.util.List;
import model.AuthResponse;
import model.UserTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import service.UserService;

/**
 *
 * @author Sebastián Velázquez Guillén
 */
@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    private final JwtUtil jwtUtil;

    @Autowired
    public UserController(UserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    @GetMapping("/userById")
    public UserTO getUserById(@RequestParam int idParam) {
        return userService.getUserById(idParam);
    }
    
    @GetMapping("/userByMail")
    public Integer getUserByMail(@RequestParam String emailUserParam) {
        return userService.getUserByMail(emailUserParam);
    }

    @GetMapping("/allUsers")
    public List<UserTO> getAllUsers() {
        return userService.getAllUsers();
    }
    
    @GetMapping("/usersBySearch")
    public List<UserTO> getUsersBySearch(@RequestParam String searchParam, @RequestParam String statusParam, @RequestParam String rolParam) {
        return userService.getUsersBySearch(searchParam, statusParam, rolParam);
    }

    @GetMapping("/verifiedUser")
    public ResponseEntity<?> getVerifiedUser(@RequestParam String userParam, @RequestParam String passwordParam) {
        AuthResponse response;
        UserTO user = userService.getVerifiedUser(userParam, passwordParam);
        if (user != null) {
            if (user.getStatusUser().getCodeDetail().equals("ACTIVATED_USER")) {
                String token = jwtUtil.generateToken(user.getIdUser());
                response = new AuthResponse(token, user);
                return ResponseEntity.ok(response);
            } else {
                return ResponseEntity.status(401).body("Credenciales inválidas");
            }
        } else {
            response = new AuthResponse("", user);
            return ResponseEntity.ok(response);
        }
    }

    @PostMapping("/createUser")
    public Integer createUser(@RequestBody(required = true) UserTO user) {
        return userService.createUser(user);
    }

    @PutMapping("/updateUser")
    public UserTO updateUser(@RequestBody(required = true) UserTO user) {
        return userService.updateUser(user);
    }
    
    @PutMapping("/updatePassword")
    public Integer updatePassword(@RequestParam int idParam, @RequestParam String passwordParam) {
        return userService.updatePassword(idParam, passwordParam);
    }
}
