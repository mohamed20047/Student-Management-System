package com.example.Student.Management.System.Dto;

import java.util.Set;

public class StudentDto {
    private String name;

    private String email;

    private Set<Long> courseIds;


    public StudentDto() {}

    public StudentDto(String name, String email ) {
        this.name = name;
        this.email = email;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Set<Long> getCourseIds() { return courseIds; }
    public void setCourseIds(Set<Long> courseIds) { this.courseIds = courseIds; }
}
