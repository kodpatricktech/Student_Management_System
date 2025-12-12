
public class StudentManager {
    private Student[] students = new Student[50];
    private int studentCount = 0;


    public void addStudent(Student student) {
        if (studentCount < students.length) {
            students[studentCount++] = student;
            // No "Student added successfully!" message here
        } else {
            System.out.println("Student list is full!");
        }
    }

    public Student findStudent(String studentId) {
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getStudentId().equals(studentId)) return students[i];
        }
        return null;
    }


    public void viewAllStudents() {
        viewAllStudents(null);
    }


    public void viewAllStudents(GradeManager gradeManager) {
        String line = "---------------------------------------------------------------";
        System.out.println();
        System.out.println("STUDENT LISTING");
        System.out.println();
        System.out.println(line);
        System.out.println("STU ID  | NAME               | TYPE    | AVG GRADE | STATUS");
        System.out.println(line);

        double totalAvg = 0.0;
        int studentsWithAvg = 0;

        for (int i = 0; i < studentCount; i++) {
            Student s = students[i];
            String id = s.getStudentId();
            String name = s.getName();
            String type = s.getStudentType();

            double avg = 0.0;
            int enrolledSubjects = 0;
            boolean honorsEligible = false;

            if (gradeManager != null) {
                avg = gradeManager.calculateOverallAverage(id);
                enrolledSubjects = gradeManager.countDistinctSubjects(id);
            }

            String status = s.isPassing(avg) ? "Passing" : "Failing";
            String avgStr = String.format("%.1f%%", avg);
            String passingGradeStr = String.format("%.0f%%", s.getPassingGrade());

            if ("Honors".equalsIgnoreCase(type)) {
                honorsEligible = avg >= 85.0;
            }


            System.out.printf(" %-6s | %-18s | %-7s | %-9s | %-7s%n",
                    id, name, type, avgStr, status);


            System.out.print("   Enrolled Subjects: " + enrolledSubjects);
            System.out.print(" | Passing Grade: " + passingGradeStr);
            if ("Honors".equalsIgnoreCase(type)) {
                System.out.print(" | " + (honorsEligible ? "Honors Eligible" : "Not Honors Eligible"));
            }
            System.out.println();
            System.out.println(line);

            if (gradeManager != null) {
                totalAvg += avg;
                studentsWithAvg++;
            }
        }

        System.out.println();
        System.out.println("Total Students: " + studentCount);
        String classAvgStr = (studentsWithAvg > 0)
                ? String.format("%.1f%%", totalAvg / studentsWithAvg)
                : "N/A";
        System.out.println("Average Class Grade: " + classAvgStr);
    }

    public int getStudentCount() {
        return studentCount;
    }


    public boolean hasStudentWithDetails(String name, int age, String email, String phone) {
        // Normalize inputs for comparison
        String n = name == null ? "" : name.trim();
        String e = email == null ? "" : email.trim().toLowerCase();
        String p = phone == null ? "" : phone.trim();

        return false;
    }


}
