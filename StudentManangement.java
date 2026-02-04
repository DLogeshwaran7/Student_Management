

import java.util.Scanner;

public class StudentManagement {
	static Scanner sc = new Scanner(System.in);
    static Student[] student = new Student[100];
    static int count=0;
    
    public static void addStudent() {
    	System.out.println("Enter the name : ");
    	String name=sc.next();
    	System.out.println("Enter the rollno : ");
    	int roll =sc.nextInt();
    	//to check duplicate is there or not
    	for(int i=0;i<count;i++) {
    		if(student[i].getRoll()==roll) {
    			System.out.println("Roll no is already Existed !");
    			return;
    		}
    	}
    	System.out.println("Enter the mark : ");
    	int mark = sc.nextInt();
    	student[count++]=new Student(name,roll,mark);
    }
    
    public static void displayAll() {
    	//To display all the students
    	for(int i=0;i<count;i++) {
    		student[i].display();
    	}
    }
    
    public static void searchByRoll() {
    	System.out.println("Enter the roll no : ");
    	int roll=sc.nextInt();
    	for(int i=0;i<count;i++) {
    		if(student[i].getRoll()==roll) {
    			System.out.println("Student is found !");
    			student[i].display();
    			return;
    		}
    	}
    	System.out.println("Student is not in the list...");
    }
    
    public static void ubdateMark() {
    	System.out.println("Enter the roll no to ubdate the mark : ");
    	int roll=sc.nextInt();
    	for(int i=0;i<count;i++) {
    		if(student[i].getRoll()==roll) {
    			System.out.println("Enter the marks to ubdate : ");
    			int ubMark=sc.nextInt();
    			student[i].ubdateMark(ubMark);
    			return;
    		}
    	}
    	System.out.println("Student was not found..");
    }
    
  
    
    
    public static void main(String[] args) {
    	int choice;
    	do {
        System.out.println("============================ ");
		System.out.println("1 : Add Student");
		System.out.println("2 : Display all the Students");
		System.out.println("3 : To ubdate the mark");
		System.out.println("4 : To search the Student");
		System.out.println("5 : Exit");
		System.out.println("Enter Your Choice");
		
		choice=sc.nextInt();
		switch(choice) {
		case 1:
			addStudent();
			break;
		case 2:
			displayAll();
			break;
		case 3:
			ubdateMark();
			break;
		case 4:
			searchByRoll();
			break;
		case 5:
			System.out.println("Thank you !");
			break;
		default:
			System.out.println("Invalid choice Try again");
		}
		}while(choice!=5);
	}
    
}
