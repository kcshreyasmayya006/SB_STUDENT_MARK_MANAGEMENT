package com.example.studentmarks.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "student_marks")
public class Mark {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String studentName;

    @Column(nullable = false, length = 100)
    private String subject;

    @Column(nullable = false)
    private Integer marks;

    @Column(nullable = false)
    private LocalDate examDate;

    public Mark() {}
    public Mark(String studentName, String subject, Integer marks, LocalDate examDate) {
        this.studentName = studentName; this.subject = subject; this.marks = marks; this.examDate = examDate;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    public Integer getMarks() { return marks; }
    public void setMarks(Integer marks) { this.marks = marks; }
    public LocalDate getExamDate() { return examDate; }
    public void setExamDate(LocalDate examDate) { this.examDate = examDate; }
}
