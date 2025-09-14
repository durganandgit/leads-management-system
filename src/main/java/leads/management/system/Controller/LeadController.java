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

@Controller
@RequestMapping("/admin/leads")
public class LeadController {

    @Autowired
    private LeadRepository leadRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DealRepository dealRepository;

    // List all leads
    @GetMapping
    public String showLeads(Model model) {
        model.addAttribute("leads", leadRepository.findAll());
        return "admin/leads";
    }

    // Show add form
    @GetMapping("/add")
    public String addLeadForm(Model model) {
        model.addAttribute("lead", new Lead());
        model.addAttribute("volumes", LeadVolume.values());
        model.addAttribute("users", userRepository.findAll());
        return "admin/add-lead";
    }

    // Save new lead with owner
    @PostMapping("/add")
    public String saveLead(@ModelAttribute Lead lead, Principal principal) {
        User owner = userRepository.findByEmail(principal.getName()).orElse(null);
        lead.setOwner(owner); // ✅ Save owner (logged-in user)
        leadRepository.save(lead);
        return "redirect:/admin/leads";
    }

    // Show edit form
    @GetMapping("/edit/{id}")
    public String editLeadForm(@PathVariable Long id, Model model) {
        Lead lead = leadRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid lead ID: " + id));
        model.addAttribute("lead", lead);
        model.addAttribute("volumes", LeadVolume.values());
        model.addAttribute("users", userRepository.findAll());
        return "admin/edit-lead";
    }

    // Update lead
    @PostMapping("/update/{id}")
    public String updateLead(@PathVariable Long id, @ModelAttribute Lead updatedLead) {
        Lead lead = leadRepository.findById(id).orElseThrow();
        lead.setName(updatedLead.getName());
        lead.setStoreName(updatedLead.getStoreName());
        lead.setAddress(updatedLead.getAddress());
        lead.setEmail(updatedLead.getEmail());
        lead.setPhone(updatedLead.getPhone());
        lead.setVolume(updatedLead.getVolume());
        lead.setAssignedUser(updatedLead.getAssignedUser());

        leadRepository.save(lead);
        return "redirect:/admin/leads";
    }

    // Delete lead
    @GetMapping("/delete/{id}")
    public String deleteLead(@PathVariable Long id) {
        leadRepository.deleteById(id);
        return "redirect:/admin/leads";
    }

    // Move lead to deal
    @GetMapping("/move-to-deal/{id}")
    public String moveToDeal(@PathVariable Long id) {
        Lead lead = leadRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid lead ID"));

        Deal deal = new Deal();
        deal.setName(lead.getName());
        deal.setStoreName(lead.getStoreName());
        deal.setAddress(lead.getAddress());
        deal.setEmail(lead.getEmail());
        deal.setPhone(lead.getPhone());
        deal.setAssignedUser(lead.getAssignedUser());
        deal.setCreatedAt(LocalDateTime.now());
        // ✅ Set the original owner (who created the lead)
        deal.setOwner(lead.getOwner());

        dealRepository.save(deal);
        leadRepository.deleteById(id);

        return "redirect:/admin/leads";
    }
}
