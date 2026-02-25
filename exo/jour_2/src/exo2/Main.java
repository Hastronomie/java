package exo2;

public class Main {
    public static void main(String[] args) {
        StudentGrade grade = new StudentGrade(0, "Toto");
        Grades grades = new Grades();
        grades.add(grade);
        grades.add(new StudentGrade(15, "Lui"));
        grades.add(new StudentGrade(5, "Krot"));
        grades.add(new StudentGrade(15, "Elle"));
        System.out.println(grades.getAverage());
        System.out.println(grades.getMedian());
        System.out.println(grades.getStandardDeviation());
        grades.removeStudentByName("Toto");
    }
}
