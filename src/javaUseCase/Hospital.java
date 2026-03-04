package javaUseCase;

public class Hospital 
{
	    private int patientId;
	    private String name;
	    private int age;
	    private String disease;
	    private boolean admitted;

	    public Hospital(int patientId, String name, int age, String disease) {
	        this.patientId = patientId;
	        this.name = name;
	        this.age = age;
	        this.disease = disease;
	        this.admitted = false; // initially not admitted
	    }

	    public void admitPatient() {
	        if (!admitted) {
	            admitted = true;
	            System.out.println(name + " has been admitted to the hospital.");
	        } else {
	            System.out.println(name + " is already admitted.");
	        }
	    }

	    public void dischargePatient() {
	        if (admitted) {
	            admitted = false;
	            System.out.println(name + " has been discharged.");
	        } else {
	            System.out.println(name + " is not currently admitted.");
	        }
	    }

	    public void updateDisease(String newDisease) {
	        this.disease = newDisease;
	        System.out.println("Disease updated to: " + newDisease);
	    }

	    public void displayPatientInfo() 
	    {
	        System.out.println("Patient ID: " + patientId);
	        System.out.println("Name: " + name);
	        System.out.println("Age: " + age);
	        System.out.println("Disease: " + disease);
	        System.out.println("Admitted: " + admitted);
	    }
	    public static void main(String[] args) 
	    {
	    	
	        Hospital acc1 = new Hospital(1001, "Aarthi",22, "fever");
	        
	        acc1.displayPatientInfo();
	        
	        acc1.admitPatient();
	        acc1.dischargePatient();
	        
	        acc1.updateDisease("cold");
	    }

	}



