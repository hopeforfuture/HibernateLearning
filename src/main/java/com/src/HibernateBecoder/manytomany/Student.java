package com.src.HibernateBecoder.manytomany;

import java.util.HashSet;
import java.util.Set;
import jakarta.persistence.OneToMany;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "students")
public class Student {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(nullable = false)
	private String name;
	
	@Column(nullable = false, unique = true)
	private String email;
	
	@Column(nullable = false)
	private String contact;
	
	@OneToMany(
	    mappedBy = "student",
	    cascade = {CascadeType.PERSIST, CascadeType.MERGE}
	)
	private Set<StudentCourse> enrollments = new HashSet<>();
	
	public void addEnrollment(StudentCourse enrollment) {

	    enrollments.add(enrollment);

	    enrollment.setStudent(this);

	    Course course = enrollment.getCourse();

	    if (course != null) {
	        course.getEnrollments().add(enrollment);
	    }
	}
}
