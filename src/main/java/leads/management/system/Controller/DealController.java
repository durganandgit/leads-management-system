package leads.management.system.Controller;


import leads.management.system.Entity.Deal;
import leads.management.system.repository.DealRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/deals")
public class DealController {

    @Autowired
    private DealRepository dealRepository;

    @GetMapping
    public String showDeals(Model model) {
        model.addAttribute("deals", dealRepository.findAll());
        return "admin/deals"; // This will load templates/admin/deals.html
    }
}
