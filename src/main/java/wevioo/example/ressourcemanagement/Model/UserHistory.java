package wevioo.example.ressourcemanagement.Model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_history")
public class UserHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    private User userId;

    private String fieldChanged;
    private String oldValue;
    private String newValue;

    @ManyToOne
    @JoinColumn(name = "created_by")
    private User UpdatedBy;
    private LocalDateTime UpdatedDate;



}
