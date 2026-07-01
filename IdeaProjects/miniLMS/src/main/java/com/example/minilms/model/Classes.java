package com.example.minilms.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
@Entity
@Data
public class ClassEntity {
    @Id @GeneratedValue
    private Long id;

    private String name;
    private String subject;
    private int dayOfWeek;
    private String timeSlot;
    private String teacherName;
    private int maxStudents;
}