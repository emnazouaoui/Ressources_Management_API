package wevioo.example.ressourcemanagement.Model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "imputation")
public class Imputation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private Date date;
    private Double hours;
    private String comment;

    @OneToMany
    private List<Task> tasks;

    @ManyToOne
    private User UserId;

    @ManyToOne
    @JoinColumn(name = "created_by")
    private User createdBy;
    private LocalDateTime createdDate;

    @ManyToOne
    @JoinColumn(name = "updated_by")
    private User UpdatedBy;
    private LocalDateTime UpdatedDate;
}
