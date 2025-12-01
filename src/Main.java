
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager studentManager = new StudentManager();
        GradeManager gradeManager = new GradeManager();

        // Preload sample students
        studentManager.addStudent(new RegularStudent("Alice Johnson", 18, "alice@mail.com", "12345"));
        studentManager.addStudent(new RegularStudent("Bob Smith", 19, "bob@mail.com", "67890"));
        studentManager.addStudent(new RegularStudent("Carol Martinez", 20, "carol@mail.com", "11111"));
        studentManager.addStudent(new HonorsStudent("David Chen", 21, "david@mail.com", "22222"));
        studentManager.addStudent(new HonorsStudent("Emma Wilson", 22, "emma@mail.com", "33333"));

        while (true) {
            System.out.println("\n==============================");
            System.out.println(" STUDENT GRADE MANAGEMENT MENU");
            System.out.println("==============================");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Record Grade");
            System.out.println("4. View Grade Report");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1: {
                    System.out.println("\n--- Add Student ---");
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter age: ");
                    int age;
                    try {
                        age = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid age!");
                        break;
                    }

                    System.out.print("Enter email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Select type (1-Regular, 2-Honors): ");
                    int type;
                    try {
                        type = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid type!");
                        break;
                    }

                    Student student = (type == 1)
                            ? new RegularStudent(name, age, email, phone)
                            : new HonorsStudent(name, age, email, phone);
                    studentManager.addStudent(student);
                    System.out.println("Student added successfully!");
                    System.out.println("Press Enter to continue...");
                    sc.nextLine();
                    break;
                }

                case 2: {
                    System.out.println("\n--- View Students ---");
                    // Uses formatted table and shows enrolled subjects, passing grade, honors eligibility
                    studentManager.viewAllStudents(gradeManager);
                    System.out.println("Press Enter to continue...");
                    sc.nextLine();
                    break;
                }

                case 3: {
                    System.out.println("\n--- Record Grade ---");
                    System.out.print("Enter Student ID: ");
                    String studentId = sc.nextLine();
                    Student found = studentManager.findStudent(studentId);
                    if (found == null) {
                        System.out.println("Student not found!");
                        System.out.println("Press Enter to continue...");
                        sc.nextLine();
                        break;
                    }

                    // Show student details
                    double currentAvg = gradeManager.calculateOverallAverage(studentId);
                    System.out.println("\nStudent Details:");
                    System.out.println("Name: " + found.getName());
                    System.out.println("Type: " + found.getStudentType());
                    System.out.println("Current Average: " + String.format("%.1f%%", currentAvg));

                    // Subject type options
                    System.out.println("\nSubject Type:");
                    System.out.println("1. Core Subject (Mathematics, English, Science)");
                    System.out.println("2. Elective Subject (Music, Art, Physical Education)");
                    System.out.print("Select type (1-2): ");
                    int subType;
                    try {
                        subType = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid subject type!");
                        System.out.println("Press Enter to continue...");
                        sc.nextLine();
                        break;
                    }

                    // Subject choices based on selection
                    String chosenSubjectName = "";
                    String chosenSubjectCode = "";
                    if (subType == 1) {
                        System.out.println("Available Core Subjects:");
                        System.out.println("1. Mathematics  2. English  3. Science");
                        System.out.print("Select subject (1-3): ");
                        int choiceSub;
                        try {
                            choiceSub = Integer.parseInt(sc.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid choice!");
                            System.out.println("Press Enter to continue...");
                            sc.nextLine();
                            break;
                        }
                        switch (choiceSub) {
                            case 1: chosenSubjectName = "Mathematics"; chosenSubjectCode = "MATH"; break;
                            case 2: chosenSubjectName = "English"; chosenSubjectCode = "ENG"; break;
                            case 3: chosenSubjectName = "Science"; chosenSubjectCode = "SCI"; break;
                            default:
                                System.out.println("Invalid choice!");
                                System.out.println("Press Enter to continue...");
                                sc.nextLine();
                                break;
                        }
                    } else if (subType == 2) {
                        System.out.println("Available Elective Subjects:");
                        System.out.println("1. Music  2. Art  3. Physical Education");
                        System.out.print("Select subject (1-3): ");
                        int choiceSub;
                        try {
                            choiceSub = Integer.parseInt(sc.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid choice!");
                            System.out.println("Press Enter to continue...");
                            sc.nextLine();
                            break;
                        }
                        switch (choiceSub) {
                            case 1: chosenSubjectName = "Music"; chosenSubjectCode = "MUS"; break;
                            case 2: chosenSubjectName = "Art"; chosenSubjectCode = "ART"; break;
                            case 3: chosenSubjectName = "Physical Education"; chosenSubjectCode = "PE"; break;
                            default:
                                System.out.println("Invalid choice!");
                                System.out.println("Press Enter to continue...");
                                sc.nextLine();
                                break;
                        }
                    } else {
                        System.out.println("Invalid subject type!");
                        System.out.println("Press Enter to continue...");
                        sc.nextLine();
                        break;
                    }


                    Subject subject = (subType == 1)
                            ? new CoreSubject(chosenSubjectName, chosenSubjectCode)
                            : new ElectiveSubject(chosenSubjectName, chosenSubjectCode);

                    // Enter grade
                    System.out.print("Enter grade (0-100): ");
                    double enteredGrade;
                    try {
                        enteredGrade = Double.parseDouble(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid grade!");
                        System.out.println("Press Enter to continue...");
                        sc.nextLine();
                        break;
                    }
                    if (enteredGrade < 0 || enteredGrade > 100) {
                        System.out.println("Grade must be between 0 and 100!");
                        System.out.println("Press Enter to continue...");
                        sc.nextLine();
                        break;
                    }

                    // Create grade and confirm
                    Grade grade = new Grade(studentId, subject, enteredGrade);
                    System.out.println("\nGRADE CONFIRMATION");
                    System.out.println("Grade ID: " + grade.getGradeId());
                    System.out.println("Student: " + found.getName());
                    System.out.println("Subject: " + subject.getSubjectName());
                    System.out.println("Grade: " + String.format("%.1f", enteredGrade));
                    System.out.println("Date: " + grade.getDate());
                    System.out.print("Confirm grade? (Y/N): ");
                    String confirm = sc.nextLine();
                    if (confirm.equalsIgnoreCase("Y")) {
                        gradeManager.addGrade(grade);
                        System.out.println("Grade recorded successfully!");
                    } else {
                        System.out.println("Grade entry canceled.");
                    }

                    System.out.println("Press Enter to continue...");
                    sc.nextLine();
                    break;
                }

                case 4: {
                    System.out.println("\nVIEW GRADE REPORT");
                    System.out.print("Enter Student ID: ");
                    String id = sc.nextLine();
                    Student s = studentManager.findStudent(id);
                    if (s == null) {
                        System.out.println("Student not found!");
                        System.out.println("Press Enter to continue...");
                        sc.nextLine();
                        break;
                    }

                    // Fetch grades for student
                    Grade[] gradesForStudent = gradeManager.getGradesForStudent(id);
                    int totalGrades = 0;
                    for (Grade g : gradesForStudent) {
                        if (g != null) totalGrades++;
                    }

                    // If no grades recorded
                    if (totalGrades == 0) {
                        System.out.println("\nStudent: " + id + " - " + s.getName());
                        System.out.println("Type: " + s.getStudentType());
                        System.out.println("Passing Grade: " + String.format("%.0f%%", s.getPassingGrade()));
                        System.out.println("\nNo grades recorded for this student.");
                        System.out.println("Press Enter to continue...");
                        sc.nextLine();
                        break;
                    }

                    // Student details
                    double overallAvg = gradeManager.calculateOverallAverage(id);
                    System.out.println("\nStudent: " + id + " - " + s.getName());
                    System.out.println("Type: " + s.getStudentType());
                    System.out.println("Passing Grade: " + String.format("%.0f%%", s.getPassingGrade()));
                    System.out.println("Current Average: " + String.format("%.1f%%", overallAvg));
                    System.out.println("Status: " + (s.isPassing(overallAvg) ? "Passing" : "Failing"));

                    // Grade history table
                    System.out.println("\nGRADE HISTORY");
                    String line = "---------------------------------------------------------------";
                    System.out.println(line);
                    System.out.printf("%-8s | %-10s | %-20s | %-8s | %-6s%n",
                            "GRD ID", "DATE", "SUBJECT", "TYPE", "GRADE");
                    System.out.println(line);

                    double coreSum = 0, electiveSum = 0;
                    int coreCount = 0, electiveCount = 0;

                    // Print in reverse
                    for (int i = gradesForStudent.length - 1; i >= 0; i--) {
                        Grade g = gradesForStudent[i];
                        if (g != null) {
                            String gradeId = g.getGradeId();
                            String date = g.getDate();
                            String subjectName = g.getSubject().getSubjectName();
                            String subjectType = g.getSubject().getSubjectType();
                            double gradeVal = g.getGrade();

                            System.out.printf("%-8s | %-10s | %-20s | %-8s | %-6.1f%%%n",
                                    gradeId, date, subjectName, subjectType, gradeVal);

                            if (subjectType.equals("Core")) {
                                coreSum += gradeVal;
                                coreCount++;
                            } else {
                                electiveSum += gradeVal;
                                electiveCount++;
                            }
                        }
                    }

                    System.out.println(line);
                    String coreAvg = (coreCount > 0) ? String.format("%.1f%%", coreSum / coreCount) : "N/A";
                    String electiveAvg = (electiveCount > 0) ? String.format("%.1f%%", electiveSum / electiveCount) : "N/A";
                    String overallAvgStr = String.format("%.1f%%", overallAvg);

                    System.out.println("\nTotal Grades: " + totalGrades);
                    System.out.println("Core Subjects Average: " + coreAvg);
                    System.out.println("Elective Subjects Average: " + electiveAvg);
                    System.out.println("Overall Average: " + overallAvgStr);

                    // Performance Summary
                    System.out.println("\nPerformance Summary:");
                    boolean passingAllCore = gradeManager.checkPassingAllCoreSubjects(id, s.getPassingGrade());
                    if (passingAllCore) {
                        System.out.println("✓ Passing all core subjects");
                    } else {
                        System.out.println("✗ Not passing all core subjects");
                    }
                    if (s.isPassing(overallAvg)) {
                        System.out.println("✓ Meeting passing grade requirement (" + String.format("%.0f%%", s.getPassingGrade()) + ")");
                    } else {
                        System.out.println("✗ Not meeting passing grade requirement");
                    }

                    System.out.println("\nPress Enter to continue...");
                    sc.nextLine();
                    break;
                }

                case 5: {
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    return;
                }

                default: {
                    System.out.println("Invalid choice! Please select 1-5.");
                }
            }
        }
    }
}
