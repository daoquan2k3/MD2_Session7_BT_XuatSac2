package ss7;

import java.util.Scanner;

public class ss7_xx2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    }

    public class Course {
        private String code;
        private String title;
        public Course(String code, String title) {
            this.code = code;
            this.title = title;
        }
        public void showCourse() {
            System.out.println("Course Code: " + code);
            System.out.println("Course Title: " + title);
        }
    }

    public class Student {
        private int id;
        private String name;
        private Course course;
        public Student(int id, String name, Course course) {
            this.id = id;
            this.name = name;
            this.course = course;
        }
        public void displayInfo() {
            System.out.println("ID: " + id);
            System.out.println("Name: " + name);
        }
    }
}
