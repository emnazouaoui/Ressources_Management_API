package wevioo.example.ressourcemanagement.Model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "user_project")
public class UserProject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private BigDecimal allocationPercent;
    private Date startDate;
    private Date endDate;

    @OneToMany
    private List<User> userId;

    @OneToMany
    private List<Project> projectId;

    @ManyToOne
    @JoinColumn(name = "created_by")
    private User createdBy;
    private LocalDateTime createdDate;

    @ManyToOne
    @JoinColumn(name = "updated_by")
    private User UpdatedBy;
    private LocalDateTime UpdatedDate;
}
