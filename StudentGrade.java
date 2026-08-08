 cat > StudentGrade.java <<'EOF'
import java.util.Scanner;

public class StudentGrade {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== STUDENT GRADE SYSTEM =====");

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter Java marks: ");
        int java = sc.nextInt();

        System.out.print("Enter Python marks: ");
        int python = sc.nextInt();

        System.out.print("Enter DBMS marks: ");
        int dbms = sc.nextInt();

        System.out.print("Enter Networks marks: ");
        int networks = sc.nextInt();

        int total = java + python + dbms + networks;
        double percentage = total / 4.0;

        System.out.println("\n===== RESULT =====");
        System.out.println("Student Name: " + name);
        System.out.println("Total Marks: " + total + "/400");
        System.out.println("Percentage: " + percentage + "%");

        if (percentage >= 90)
            System.out.println("Grade: A+");
        else if (percentage >= 80)
            System.out.println("Grade: A");
        else if (percentage >= 70)
            System.out.println("Grade: B");
        else if (percentage >= 60)
            System.out.println("Grade: C");
        else if (percentage >= 50)
            System.out.println("Grade: D");
        else
            System.out.println("Grade: F");

        sc.close();
    }
}
EOF

javac StudentGrade.java

java StudentGrade <<EOF
Swathi
85
90
78
88
EOF
