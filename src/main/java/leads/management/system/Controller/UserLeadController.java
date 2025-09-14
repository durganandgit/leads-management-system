package leads.management.system.Controller;

import leads.management.system.Entity.Deal;
import leads.management.system.Entity.Lead;
import leads.management.system.Entity.LeadVolume;
import leads.management.system.Entity.User;
import leads.management.system.repository.DealRepository;
import leads.management.system.repository.LeadRepository;
import leads.management.system.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/user/leads")
public class UserLeadController {

    @Autowired
    private LeadRepository leadRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DealRepository dealRepository;

    // ✅ View user-specific leads
    @GetMapping
    public String userLeads(Model model, Principal principal) {
        User currentUser = userRepository.findByEmail(principal.getName()).orElseThrow();
        List<Lead> leads = leadRepository.findByOwner(currentUser);
        model.addAttribute("leads", leads);
        return "user/leads";
    }

    // ✅ Show form
    @GetMapping("/add")
    public String addLeadForm(Model model) {
        model.addAttribute("lead", new Lead());
        model.addAttribute("volumes", LeadVolume.values());
        return "user/add-lead";
    }

    // ✅ Save user lead
    @PostMapping("/add")
    public String saveLead(@ModelAttribute Lead lead, Principal principal) {
        User currentUser = userRepository.findByEmail(principal.getName()).orElseThrow();
        lead.setOwner(currentUser);
        leadRepository.save(lead);
        return "redirect:/user/leads";
    }

    // ✅ Move to deal
    @GetMapping("/move-to-deal/{id}")
    public String moveToDeal(@PathVariable Long id, Principal principal) {
        User currentUser = userRepository.findByEmail(principal.getName()).orElseThrow();
        Lead lead = leadRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid lead ID"));

        if (!lead.getOwner().getId().equals(currentUser.getId())) {
            throw new SecurityException("You are not allowed to move this lead to deal");
        }

        Deal deal = new Deal();
        deal.setName(lead.getName());
        deal.setStoreName(lead.getStoreName());
        deal.setAddress(lead.getAddress());
        deal.setEmail(lead.getEmail());
        deal.setPhone(lead.getPhone());
        deal.setAssignedUser(lead.getAssignedUser());
        deal.setOwner(currentUser);
        deal.setCreatedAt(LocalDateTime.now());

        dealRepository.save(deal);
        leadRepository.deleteById(id);

        return "redirect:/user/leads";
    }

    // ✅ Delete lead
    @GetMapping("/delete/{id}")
    public String deleteLead(@PathVariable Long id, Principal principal) {
        User currentUser = userRepository.findByEmail(principal.getName()).orElseThrow();
        Lead lead = leadRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid lead ID"));

        if (!lead.getOwner().getId().equals(currentUser.getId())) {
            throw new SecurityException("You are not allowed to delete this lead");
        }

        leadRepository.deleteById(id);
        return "redirect:/user/leads";
    }
}
