package com.MySchedule.demo.service.auth;




import com.MySchedule.demo.entity.security.CustomUserDetails;
import com.MySchedule.demo.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CustomUserDetailService implements UserDetailsService {
    private final UserRepository userRepository;
    @Override
    public CustomUserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        var user = userRepository.findByUsername(username);
        if(user==null)
            throw new UsernameNotFoundException("User not found with username or email: " + username);
        return new CustomUserDetails(user);
    }
}
