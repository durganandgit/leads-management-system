package leads.management.system.Controller;



import leads.management.system.Entity.Deal;
import leads.management.system.Entity.User;
import leads.management.system.repository.DealRepository;
import leads.management.system.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/user/deals")
public class UserDealController {

    @Autowired
    private DealRepository dealRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public String userDeals(Model model, Principal principal) {
        User currentUser = userRepository.findByEmail(principal.getName()).orElseThrow();
        List<Deal> deals = dealRepository.findByOwner(currentUser);
        model.addAttribute("deals", deals);
        return "user/deals";
    }
}
