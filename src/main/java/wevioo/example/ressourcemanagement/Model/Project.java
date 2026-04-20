package wevioo.example.ressourcemanagement.Model;

import jakarta.persistence.*;
import wevioo.example.ressourcemanagement.Enums.ProjectStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "project")
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;
    private String description;
    private Date startDate;
    private Date endDate;

    @Enumerated(EnumType.STRING)
    private ProjectStatus status;

    private BigDecimal progressPercent;

    @ManyToOne
    @JoinColumn(name = "assigned_user_id")
    private User projectManager;

    @ManyToOne
    private Client clientId;

    @ManyToOne
    @JoinColumn(name = "created_by")
    private User createdBy;
    private LocalDateTime createdDate;

    @ManyToOne
    @JoinColumn(name = "updated_by")
    private User UpdatedBy;
    private LocalDateTime UpdatedDate;
}
