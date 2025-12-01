
public class HonorsStudent extends Student {
    private final double passingGrade = 60.0;
    private boolean honorsEligible;

    public HonorsStudent(String name, int age, String email, String phone) {
        super(name, age, email, phone);
    }

    @Override
    public void displayStudentDetails() {
        System.out.println("ID: " + getStudentId() + " | Name: " + getName() +
                " | Type: Honors | Passing Grade: " + passingGrade +
                " | Honors Eligible: " + honorsEligible);
    }

    @Override
    public String getStudentType() { return "Honors"; }
    @Override
    public double getPassingGrade() { return passingGrade; }

    public boolean checkHonorsEligibility(double avg) {
        honorsEligible = avg >= 85.0;
        return honorsEligible;
    }
}
