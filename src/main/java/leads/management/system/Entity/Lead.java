package leads.management.system.Entity;

import jakarta.persistence.*;


import jakarta.persistence.*;

@Entity
@Table(name = "leads")
public class Lead {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String storeName;
    private String address;
    private String email;
    private String phone;

    @Enumerated(EnumType.STRING)
    private LeadVolume volume;

    @ManyToOne
    @JoinColumn(name = "assigned_user_id") // FK column in leads table
    private User assignedUser;

    @ManyToOne
    @JoinColumn(name = "owner_user_id")
    private User owner;
    // Getters & Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getStoreName() { return storeName; }
    public void setStoreName(String storeName) { this.storeName = storeName; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public LeadVolume getVolume() { return volume; }
    public void setVolume(LeadVolume volume) { this.volume = volume; }

    public User getAssignedUser() { return assignedUser; }
    public void setAssignedUser(User assignedUser) { this.assignedUser = assignedUser; }

    public User getOwner() { return owner; }
    public void setOwner(User owner) { this.owner = owner; }
}
