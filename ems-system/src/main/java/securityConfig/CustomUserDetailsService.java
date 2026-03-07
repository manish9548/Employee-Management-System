package securityConfig;



 // Apni User repository
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.smart.repository.EmployeeRepository;
@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private EmployeeRepository employeeRepository; // Instance variable

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Fix: 'employeeRepository' (lowercase) use karo, capital 'EmployeeRepository' nahi
        var employ = employeeRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));
        
        // Return a Spring Security User object
        return new org.springframework.security.core.userdetails.User(
                employ.getFirstName(), 
                employ.getPassword(), 
                new java.util.ArrayList<>() // Agar roles hain, toh yahan add karna
        );
    }
}