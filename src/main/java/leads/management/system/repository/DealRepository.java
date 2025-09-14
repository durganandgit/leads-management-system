package leads.management.system.repository;

import leads.management.system.Entity.Deal;
import leads.management.system.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DealRepository extends JpaRepository<Deal, Long> {
    List<Deal> findByOwner(User owner);

}