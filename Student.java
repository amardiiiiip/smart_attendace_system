package smartattendance.entity;
import jakarta.persistence.*;
@Entity
@Table(name="students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String rollNumber;

    private String studentClass;

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public void setStudentClass(String studentClass) {
        this.studentClass = studentClass;
    }

    public void setFaceImage(String faceImage) {
        this.faceImage = faceImage;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public String getStudentClass() {
        return studentClass;
    }

    public String getFaceImage() {
        return faceImage;
    }

    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String faceImage;

    // Getters and Setters
}