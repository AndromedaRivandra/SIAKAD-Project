package inputnilaitest.model;

public class KRS {
    private Course course;
    private double score;
    private String grade;
    private Lecturer lecturer;
    
    
    private Student student; 
            
    public KRS(Course course, Lecturer lecturer, double score) {
        this.course = course;
        this.score = score;
        this.lecturer = lecturer;
        this.grade = calculateGrade();
    }

    public Course getCourse() {
        return course;
    }
    
    public Lecturer getLecturer() {
         return lecturer;
    }
            
    public double getScore() {
        return score;
    }

    public String getGrade() {
        return grade;
    }
    
    
    public Student getStudent() {
        return student;
    }

    
    public void setStudent(Student student) {
        this.student = student;
    }

    private String calculateGrade() {
        if (score >= 85) {
            return "A";
        } else if (score >= 75) {
            return "B";
        } else if (score >= 60) {
            return "C";
        } else {
            return "D";
        }
    }
}