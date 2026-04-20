package wevioo.example.ressourcemanagement.Model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "role")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;
    private String description;
    private Boolean active;
    @ManyToOne
    @JoinColumn(name = "created_by")
    private User createdBy;
    private LocalDateTime createdDate;

    @ManyToOne
    @JoinColumn(name = "updated_by")
    private User UpdatedBy;
    private LocalDateTime UpdatedDate;

}
