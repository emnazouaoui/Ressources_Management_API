package wevioo.example.ressourcemanagement.Model;

import jakarta.persistence.*;
import wevioo.example.ressourcemanagement.Enums.Level;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private Boolean active;

    @ManyToOne
    @JoinColumn(name = "role_id")
    private Role roleId;

    @Enumerated(EnumType.STRING)
    private Level level;

    @ManyToOne
    @JoinColumn(name = "departement_id") // FK في DB
    private Departement departementId;

    @ManyToOne
    private User ManagerId;

    @ManyToOne
    @JoinColumn(name = "created_by")
    private User createdBy;
    private LocalDateTime createdDate;

    @ManyToOne
    @JoinColumn(name = "updated_by")
    private User UpdatedBy;
    private LocalDateTime UpdatedDate;
}
