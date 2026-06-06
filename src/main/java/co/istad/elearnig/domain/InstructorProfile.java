package co.istad.elearnig.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "instructor_profiles")
public class InstructorProfile {

    @Id
    private String userId;

    private String biography;

    @Column(nullable = false)
    private String facebookLink;

    @Column(nullable = false)
    private String githubLink;

    @Column(nullable = false)
    private String jobTitle;

    @Column(unique = true , nullable = false)
    private String phoneNumber;

    @OneToMany(mappedBy = "instructor")
    private List<Course> courses;

    // Getters and Setters
}