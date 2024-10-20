
package service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;
import java.util.Collections;
import model.UserTO;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserService userService;

    public CustomUserDetailsService(UserService userService) {
        this.userService = userService;
    }

    @Override
    public UserDetails loadUserByUsername(String userIdentifier) throws UsernameNotFoundException {
        UserTO user = userService.getUserById( Integer. parseInt(userIdentifier));
        if (user == null) {
            throw new UsernameNotFoundException("User not found with identifier: " + userIdentifier);
        }
        return new org.springframework.security.core.userdetails.User(
            Integer.toString(user.getIdUser()),
            user.getPasswordUser(),
            Collections.singletonList(new SimpleGrantedAuthority(user.getTypeUser().getCodeDetail()))
        );
    }
}
