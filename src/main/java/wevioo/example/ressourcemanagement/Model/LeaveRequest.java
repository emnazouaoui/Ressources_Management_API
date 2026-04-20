package wevioo.example.ressourcemanagement.Model;

import jakarta.persistence.*;
import wevioo.example.ressourcemanagement.Enums.LeaveRequestStatus;
import wevioo.example.ressourcemanagement.Enums.LeaveRequestType;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "Leave_request")
public class LeaveRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Enumerated(EnumType.STRING)
    private LeaveRequestType type;

    private Date startDate;
    private Date endDate;
    private String reason;

    @Enumerated(EnumType.STRING)
    private LeaveRequestStatus status;

    private Date requestDate;

    @ManyToOne
    private User projectManager;

    @ManyToOne
    private User userId;

    @ManyToOne
    @JoinColumn(name = "created_by")
    private User createdBy;
    private LocalDateTime createdDate;

    @ManyToOne
    @JoinColumn(name = "updated_by")
    private User UpdatedBy;
    private LocalDateTime UpdatedDate;
}
