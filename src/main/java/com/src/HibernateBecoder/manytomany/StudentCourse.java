package com.src.HibernateBecoder.manytomany;

import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(
	name="student_course",
	uniqueConstraints = {
		@UniqueConstraint(columnNames = {
				"student_id", "course_id"
		})	
	}
)
public class StudentCourse {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name="student_id", nullable = false)
	private Student student;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name="course_id", nullable = false)
	private Course course;
	
	@Column(name="enroll_date", nullable = false)
	private LocalDate enrollDate;
	
	public StudentCourse(Course course, LocalDate enrollDate) {
	    this.course = course;
	    this.enrollDate = enrollDate;
	}
}
