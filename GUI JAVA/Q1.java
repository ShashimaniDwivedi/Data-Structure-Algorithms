/* 
import java.io.*;
import java.util.*;

class Student {

    int rollNo;
    String name;
    int marks[] = new int[5];
    int total;
    float percentage;
    char grade;

    Student(int rollNo, String name, int marks[]) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    // Calculate total, percentage and grade
    void calculate() {

        total = 0;

        for (int i = 0; i < 5; i++) {
            total += marks[i];
        }

        percentage = total / 5.0f;

        if (percentage >= 90) {
            grade = 'A';
        } else if (percentage >= 75) {
            grade = 'B';
        } else if (percentage >= 50) {
            grade = 'C';
        } else if (percentage >= 35) {
            grade = 'D';
        } else {
            grade = 'F';
        }
    }
}

public class Q1 {

    public static void main(String[] args) throws IOException {

        ArrayList<Student> students = new ArrayList<>();

        // STEP 1: Read data from file
        BufferedReader br = new BufferedReader(
                new FileReader("C:\\Users\\Manas\\Desktop\\DSA\\GUI JAVA\\student.txt"));

        String line;

        while ((line = br.readLine()) != null) {

            String data[] = line.split(",");

            int rollNo = Integer.parseInt(data[0]);
            String name = data[1];

            int marks[] = new int[5];

            for (int i = 0; i < 5; i++) {
                marks[i] = Integer.parseInt(data[i + 2]);
            }

            Student s = new Student(rollNo, name, marks);

            // STEP 2: Calculate total, percentage and grade
            s.calculate();

            students.add(s);
        }

        br.close();

        // STEP 3: Sort by percentage (highest first)
        Collections.sort(students, (s1, s2) -> Float.compare(s2.percentage, s1.percentage));

        // STEP 4: Write results into results.txt
        BufferedWriter bw = new BufferedWriter(
                new FileWriter("results.txt"));

        for (Student s : students) {

            String result = s.rollNo + "," +
                    s.name + "," +
                    Arrays.toString(s.marks) + "," +
                    s.total + "," +
                    s.percentage + "," +
                    s.grade;

            bw.write(result);
            bw.newLine();
        }

        bw.close();

        System.out.println("Student results saved successfully!");

       
    }
}
 */

import java.io.*;
import java.util.*;

class Student {

    int rollNo;
    String name;
    int marks[] = new int[5];
    int total;
    float percentage;
    char grade;

    Student(int rollNo, String name, int marks[]) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    void calculate() {

        total = 0;

        for (int i = 0; i < 5; i++) {
            total += marks[i];
        }

        percentage = total / 5.0f;

        if (percentage >= 90) {
            grade = 'A';
        } else if (percentage >= 75) {
            grade = 'B';
        } else if (percentage >= 50) {
            grade = 'C';
        } else if (percentage >= 35) {
            grade = 'D';
        } else {
            grade = 'F';
        }
    }
}

public class Q1 {

    public static void main(String[] args) throws IOException {

        Student students[] = new Student[100];
        int count = 0;

        // STEP 1: Read data from file
        BufferedReader br = new BufferedReader(
                new FileReader("C:\\Users\\Manas\\Desktop\\DSA\\GUI JAVA\\student.txt"));

        String line;

        while ((line = br.readLine()) != null) {

            String data[] = line.split(",");

            int rollNo = Integer.parseInt(data[0]);
            String name = data[1];

            int marks[] = new int[5];

            for (int i = 0; i < 5; i++) {
                marks[i] = Integer.parseInt(data[i + 2]);
            }

            Student s = new Student(rollNo, name, marks);

            // STEP 2: Calculate result
            s.calculate();

            students[count++] = s;

        }

        br.close();

        // STEP 3: Bubble Sort (Highest percentage first)

        for (int i = 0; i < count - 1; i++) {

            for (int j = 0; j < count - i - 1; j++) {

                if (students[j].percentage < students[j + 1].percentage) {

                    Student temp = students[j];

                    students[j] = students[j + 1];

                    students[j + 1] = temp;
                }
            }
        }

        // STEP 4: Write results into results.txt

        BufferedWriter bw = new BufferedWriter(
                new FileWriter("results.txt"));

        for (int i = 0; i < count; i++) {

            Student s = students[i];

            String result = s.rollNo + "," +
                    s.name + "," +
                    Arrays.toString(s.marks) + "," +
                    s.total + "," +
                    s.percentage + "," +
                    s.grade;

            bw.write(result);
            bw.newLine();
        }

        bw.close();

        System.out.println("Student results saved successfully!");

    }
}
