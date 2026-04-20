package wevioo.example.ressourcemanagement.Model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "project_history")
public class ProjectHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    private Project projectId;

    private String fieldChanged;
    private String oldValue;
    private String newValue;

    @ManyToOne
    @JoinColumn(name = "created_by")
    private User UpdatedBy;
    private LocalDateTime UpdatedDate;
}
