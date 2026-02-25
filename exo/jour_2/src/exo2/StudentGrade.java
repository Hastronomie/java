package exo2;

public class StudentGrade implements Comparable<StudentGrade> {
    public int grade;
    public String name ;

    public StudentGrade(int grade, String name) {
        this.grade = grade;
        this.name = name;
    }

    public int compareTo(StudentGrade grade) {
//        if (this.value > c.value)
//            return 1;
//        if (this. value == c.value)
//            return 0;
//        return -1;
        return this.grade - grade.grade;
    }
}
