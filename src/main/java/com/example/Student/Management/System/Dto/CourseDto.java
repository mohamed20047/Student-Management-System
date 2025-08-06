package com.example.Student.Management.System.Dto;



import java.util.Set;

public class CourseDto {


    private String name;

    private String description;


    private Long categoryId;

    private String categoryName;
    private Set<Long> studentIds;

    public CourseDto() {}

    public CourseDto(String name, String description, Long categoryId) {
        this.name = name;
        this.description = description;
        this.categoryId = categoryId;
    }


    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    public Set<Long> getStudentIds() { return studentIds; }
    public void setStudentIds(Set<Long> studentIds) { this.studentIds = studentIds; }
}
