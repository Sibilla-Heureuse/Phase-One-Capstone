public class GraduateStudent extends Student {
    private double researchFee;
    public GraduateStudent (String name, String email, String studentID, String department, double researchFee  ){
        super(name, email, studentID, department);
        this.researchFee = researchFee;
    }

    public double calculateTuition(){
        double perCreditRate = 100;
        int totalCredits = getCourses().size();
        return totalCredits * perCreditRate + researchFee;

    }
}
