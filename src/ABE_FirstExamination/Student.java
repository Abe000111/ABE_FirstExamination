
package ABE_FirstExamination;
        

public class Student {
    private String fullName;
    private String address;
    private int gradeLevel;
    private String gender;
    private double gwa;
    private String remarks;

   
    
    public Student(String fullName, String address, int gradeLevel, String gender, double gwa) {
        this.fullName = fullName;
        this.address = address;
        this.gradeLevel = gradeLevel;
        this.gender = gender;
        this.gwa = gwa;
        if(gwa >= 75){
            this.remarks = "Passed";
        } else this.remarks = "Failed";
    }

    
    //Display student information
    public void displayInfo() {
        System.out.println("Full Name: "   +   fullName);
        System.out.println("Address: "     +    address);
        System.out.println("Grade Level: " + gradeLevel);
        System.out.println("Gender: "      +     gender);
        System.out.println("GWA: "         +  gwa + "%");
        System.out.println("Remarks: "     +    remarks);
        System.out.println("==============================");
    }
     
    
    //removal for students
    public String getFullName() {
        return fullName;
    }
    
}
