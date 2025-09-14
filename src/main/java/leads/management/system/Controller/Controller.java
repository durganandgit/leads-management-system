package leads.management.system.Controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;

@org.springframework.stereotype.Controller
public class Controller {




        @GetMapping("/login")
        public String loginPage() {
            return "login"; // Thymeleaf template
        }

        @GetMapping("/admin/dashboard")
        public String dashboard(Model model, Principal principal) {
            model.addAttribute("username", principal.getName());
            return "admin-dashboard";
        }
    }


