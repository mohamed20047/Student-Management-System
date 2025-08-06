package com.example.Student.Management.System.Dto;

import java.util.List;

public class CategoryDto {

    private String name;

    private List<Long> courseIds;

    public CategoryDto() {}

    public CategoryDto(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Long> getCourseIds() { return courseIds; }
    public void setCourseIds(List<Long> courseIds) { this.courseIds = courseIds; }
}
