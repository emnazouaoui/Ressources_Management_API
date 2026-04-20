package wevioo.example.ressourcemanagement.Model;

import jakarta.persistence.*;
import wevioo.example.ressourcemanagement.Enums.ClientType;

import java.time.LocalDateTime;

@Entity
@Table(name = "client")
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;
    private String address;
    private String company;
    private String email;
    private String phone;

    @Enumerated(EnumType.STRING)
    private ClientType typeClient;

    @ManyToOne
    @JoinColumn(name = "created_by")
    private User createdBy;
    private LocalDateTime createdDate;

    @ManyToOne
    @JoinColumn(name = "updated_by")
    private User UpdatedBy;
    private LocalDateTime UpdatedDate;

}
