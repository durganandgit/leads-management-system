package leads.management.system.repository;


import leads.management.system.Entity.Lead;
import leads.management.system.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeadRepository extends JpaRepository<Lead, Long> {
    List<Lead> findByOwner(User owner);
}
