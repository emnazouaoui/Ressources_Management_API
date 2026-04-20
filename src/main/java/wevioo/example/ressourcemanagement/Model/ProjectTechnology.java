package wevioo.example.ressourcemanagement.Model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "project_technology")
public class ProjectTechnology {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @OneToMany
    private List<Project> projectId;

    @OneToMany
    private List<Technology> technologyId;

    @ManyToOne
    @JoinColumn(name = "created_by")
    private User createdBy;
    private LocalDateTime createdDate;

    @ManyToOne
    @JoinColumn(name = "updated_by")
    private User UpdatedBy;
    private LocalDateTime UpdatedDate;
}
