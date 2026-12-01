package kh.edu.istad.javarestapipractice.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Struct;
import java.util.UUID;
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "e1_customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(unique = true, length = 38)
    private String email;
    @Column(unique = true, length = 10)
    private String phoneNumber;
    @Column(nullable = false)
    private Boolean status;

    @OneToOne
    private User user;
}