package Backend;

import java.io.Serializable;

public class Student implements Serializable {
    private final String id;
    private String name;
    private float grade;
    private int section;

    public Student(String id, String name, float grade, int section) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("ID cannot be empty");
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Name cannot be empty");
        if (grade < 0 || grade > 4.0) throw new IllegalArgumentException("Grade must be between 0 and 4.0");
        if (section <= 0) throw new IllegalArgumentException("Section must be positive");
        this.id = id;
        this.name = name;
        this.grade = grade;
        this.section = section;
    }

    public Student() {
        this.id = "";
        this.name = "";
        this.grade = 0.0f;
        this.section = 0;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Name cannot be empty");
        this.name = name;
    }
    public float getGrade() { return grade; }
    public void setGrade(float grade) {
        if (grade < 0 || grade > 4.0) throw new IllegalArgumentException("Grade must be between 0 and 4.0");
        this.grade = grade;
    }
    public int getSection() { return section; }
    public void setSection(int section) {
        if (section <= 0) throw new IllegalArgumentException("Section must be positive");
        this.section = section;
    }

    @Override
    public String toString() {
        return "Student{id='" + id + "', name='" + name + "', grade=" + grade + ", section=" + section + "}";
    }
}