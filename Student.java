import java.io.Serializable;
import java.time.LocalDate;
import java.time.Period;

/**
 * Represents a student with all required fields and behaviors.
 */
public class Student implements Serializable {
    private String eduid;
    private String studentId;
    private LocalDate birthdate;
    private String name;
    private String address;
    private String parentNames;
    private String parentPhone;
    private String parentEmail;
    private int grade;
    private String gender;
    private String accommodations;
    private String readingLevel;
    private boolean withdrawn;

    public Student(String eduid, String studentId, LocalDate birthdate, String name, String address,
                   String parentNames, String parentPhone, String parentEmail, int grade,
                   String gender, String accommodations, String readingLevel) {
        this.eduid = eduid;
        this.studentId = studentId;
        this.birthdate = birthdate;
        this.name = name;
        this.address = address;
        this.parentNames = parentNames;
        this.parentPhone = parentPhone;
        this.parentEmail = parentEmail;
        this.grade = grade;
        this.gender = gender;
        this.accommodations = accommodations;
        this.readingLevel = readingLevel;
        this.withdrawn = false;
    }

    // Advance grade or graduate
    public void advanceGrade() {
        if (grade < 12) {
            grade++;
        } else {
            System.out.println(name + " has graduated.");
        }
    }

    // Withdraw student
    public void withdraw() {
        withdrawn = true;
    }

    // Calculate age
    public int getAge() {
        return Period.between(birthdate, LocalDate.now()).getYears();
    }

    // Getters for all fields
    public String getEduid() { return eduid; }
    public String getStudentId() { return studentId; }
    public LocalDate getBirthdate() { return birthdate; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getParentNames() { return parentNames; }
    public String getParentPhone() { return parentPhone; }
    public String getParentEmail() { return parentEmail; }
    public int getGrade() { return grade; }
    public String getGender() { return gender; }
    public String getAccommodations() { return accommodations; }
    public String getReadingLevel() { return readingLevel; }
    public boolean isWithdrawn() { return withdrawn; }

    @Override
    public String toString() {
        return String.format("""
                Name: %s
                EDUID: %s
                Student ID: %s
                Age: %d
                Birthdate: %s
                Address: %s
                Parent Names: %s
                Parent Phone: %s
                Parent Email: %s
                Grade: %d
                Gender: %s
                Special Accommodations: %s
                Reading Level: %s
                Withdrawn: %s
                """, name, eduid, studentId, getAge(), birthdate, address, parentNames,
                parentPhone, parentEmail, grade, gender, accommodations, readingLevel,
                withdrawn ? "Yes" : "No");
    }
}