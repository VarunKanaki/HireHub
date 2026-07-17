package com.varun.HireHub.security.user;

import com.varun.HireHub.entity.User;
import com.varun.HireHub.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor //automatic constructor injection for all the objects . no need to use field injection(@Autowired)

public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow(
                                ()->
                                        new UsernameNotFoundException("User not found with email: "+email)
                        );



        return new CustomUserDetails(user);
    }
}
