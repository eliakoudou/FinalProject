package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Department dept = new Department("humanities");
        Course course = new Course("anarchy, religion and the state", 2, dept);

        course.addAssignment("Exam01", 20);
        course.addAssignment("Final exam", 80);

        Student student1 = new Student("Melissa Grant", Student.Gender.MALE, null, dept);
        Student student2 = new Student("Grace Reiter", Student.Gender.FEMALE, null, dept);

        student1.registerCourse(course);
        student2.registerCourse(course);

        course.generateScores();
        course.displayScores();
    }
}
