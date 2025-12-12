
import java.util.HashSet;
import java.util.ArrayList;
import java.util.List;

public class GradeManager {
    private Grade[] grades = new Grade[200];
    private int gradeCount = 0;

    public void addGrade(Grade grade) {
        if (gradeCount < grades.length) {
            grades[gradeCount++] = grade;
            System.out.println("Grade recorded successfully!");
        } else {
            System.out.println("Grade list is full!");
        }
    }

    public void viewGradesByStudent(String studentId) {
        System.out.println("Grades for Student ID: " + studentId);
        for (int i = gradeCount - 1; i >= 0; i--) { // reverse chronological
            if (grades[i].getStudentId().equals(studentId)) {
                grades[i].displayGradeDetails();
            }
        }
    }

    public double calculateOverallAverage(String studentId) {
        double sum = 0; int count = 0;
        for (int i = 0; i < gradeCount; i++) {
            Grade g = grades[i];
            if (g != null && g.getStudentId().equals(studentId)) {
                sum += g.getGrade();
                count++;
            }
        }
        return count > 0 ? sum / count : 0.0;
    }

    // NEW: Count distinct subjects (by subject code) a student has grades for
    public int countDistinctSubjects(String studentId) {
        HashSet<String> codes = new HashSet<>();
        for (int i = 0; i < gradeCount; i++) {
            Grade g = grades[i];
            if (g != null && g.getStudentId().equals(studentId) && g.getSubject() != null) {
                String code = g.getSubject().getSubjectCode();
                if (code != null) {
                    codes.add(code);
                }
            }
        }
        return codes.size();
    }

    public int getGradeCount() { return gradeCount; }

    // <-- REPLACE THIS METHOD
    public Grade[] getGradesForStudent(String id) {
        List<Grade> result = new ArrayList<>();
        for (int i = 0; i < gradeCount; i++) {
            Grade g = grades[i];
            if (g != null && g.getStudentId().equals(id)) {
                result.add(g);
            }
        }
        return result.toArray(new Grade[0]);
    }

    public boolean checkPassingAllCoreSubjects(String studentId, double passingGrade) {
        boolean allPassed = true;
        for (int i = 0; i < gradeCount; i++) {
            Grade g = grades[i];
            if (g != null && g.getStudentId().equals(studentId) &&
                    g.getSubject().getSubjectType().equals("Core")) {
                if (g.getGrade() < passingGrade) {
                    allPassed = false;
                    break;
                }
            }
        }
        return allPassed;
    }
}
