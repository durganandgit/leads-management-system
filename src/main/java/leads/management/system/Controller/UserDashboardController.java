package leads.management.system.Controller;

import leads.management.system.Entity.User;
import leads.management.system.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;

@Controller
@RequestMapping("/user")
public class UserDashboardController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/dashboard")
    public String userDashboard(Model model, Principal principal) {
        // Get the logged-in user's email
        String email = principal.getName();

        // Fetch user from DB
        User user = userRepository.findByEmail(email).orElseThrow();

        // Add data to the model
        model.addAttribute("email", user.getEmail());
        model.addAttribute("userName", user.getName());

        return "user/dashboard"; // This will load templates/user/dashboard.html
    }
}
