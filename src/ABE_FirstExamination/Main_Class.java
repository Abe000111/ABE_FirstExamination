package ABE_FirstExamination;

import java.util.ArrayList;
import java.util.Scanner;

public class Main_Class {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        boolean running = true;

        System.out.println("\n\n\n========= Student Enrollment System =========");

        while (running) {
            System.out.println("1.      Add Student");
            System.out.println("2.      Remove Student");
            System.out.println("3.      Display All Students");
            System.out.println("4.      Exit");
            System.out.print("Option: ");
            
            String Option = input.nextLine();

            switch (Option) {
                case "1": //Ads
                    try {
                        
                        System.out.print("\nEnter Full Name: ");
                        String fullName = input.nextLine();

                        System.out.print("Enter Address: ");
                        String address = input.nextLine();

                        System.out.print("Enter Grade Level: ");
                        int gradeLevel = Integer.parseInt(input.nextLine());

                        System.out.print("Enter Gender: ");
                        String gender = input.nextLine();

                        System.out.print("Enter GWA: ");
                        double gwa = Double.parseDouble(input.nextLine());

                        students.add(new Student(fullName, address, gradeLevel, gender, gwa));
                        System.out.println("Student added.");

                        
                        
                    } catch (Exception e) {
                        System.out.println("Inccorect, Please try again.");
                    }
                    break;
                    
                    

                case "2": //Remove
                    if (students.isEmpty()) {
                        System.out.println("No students to remove.");
                        
                        
                    } else {
                        
                        System.out.print("\nInput the full name of the student of removal: ");
                        String nameRemove = input.nextLine();
                        boolean found = false;

                        
                        for (int i = 0; i < students.size(); i++) {
                            if (students.get(i).getFullName().equalsIgnoreCase(nameRemove)) {
                                students.remove(i);
                                found = true;
                                System.out.println("Student removed");
                                break;
                                
                                
                            }
                        }

                        
                        
                        if (!found) {
                            System.out.println("Student not found.");
                        }
                    }
                    break;

                case "3": //Display 2k resolution
                    
                    if (students.isEmpty()) {
                        System.out.println("\nNo students enrolled yet.");
                        
                    } else {
                        System.out.println("\n========= Enrolled Students =========");
                        for (Student s : students) {
                            s.displayInfo();
                            
                            
                        }
                    }
                    break;

                case "4": //Exit ye
                    System.out.println("Exited program");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option, Please select again.");
            }
        }

        input.close();
    }//public
}//main class
