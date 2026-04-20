package wevioo.example.ressourcemanagement.Model;

import jakarta.persistence.*;
import wevioo.example.ressourcemanagement.Enums.Priority;
import wevioo.example.ressourcemanagement.Enums.TaskStatus;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "task")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String title;
    private String description;

    @Enumerated(EnumType.STRING)
    private TaskStatus status;

    @Enumerated(EnumType.STRING)
    private Priority priority;

    private Date startDate;
    private Date endDate;
    private Double estimatedHours;
    private Double consumedHours;

    @ManyToOne
    private Project projectId;

    @ManyToOne
    private User assignedUserId;

    @ManyToOne
    @JoinColumn(name = "created_by")
    private User createdBy;
    private LocalDateTime createdDate;

    @ManyToOne
    @JoinColumn(name = "updated_by")
    private User UpdatedBy;
    private LocalDateTime UpdatedDate;
}
