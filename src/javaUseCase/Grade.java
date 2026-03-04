package javaUseCase;

public class Grade 
{
	    private int rollNo;
	    private String name;
	    private double grade;

	    public Grade(int rollNo, String name, double grade) 
	    {
	        this.rollNo = rollNo;
	        this.name = name;
	        this.grade = grade;
	    }

	    public void updateGrade(double newGrade) 
	    {
	        if (newGrade >= 0 && newGrade <= 100) 
	        {
	            grade = newGrade;
	            System.out.println("Grade updated to: " + grade);
	        }
	    }

	    public void displayStudent() 
	    {
	        System.out.println("Roll No: " + rollNo);
	        System.out.println("Name: " + name);
	        System.out.println("Grade: " + grade);
	    }
	    public static void main(String args[])
	    {
          Grade acc1 = new Grade(1001, "Aarthi", 01);
	        acc1.displayStudent();
	        acc1.updateGrade(101);
	        
	        
	        
	    }
}


