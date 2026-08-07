package ArrayOfObjects;
import java.util.Scanner;
public class Main {
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.print("How many student to be registered?: ");
		int students = input.nextInt();
		input.nextLine();
		System.out.println();
		
		Student student[] = new Student[students];
				
		
		for(int i = 0; i < student.length; i++) {
			
			System.out.print("Student name #" + (i+1) + ": ");
			String name = input.nextLine();
			
			System.out.print("Year: ");
			int year = input.nextInt();
			input.nextLine();
			
			System.out.print("Course: ");
			String course = input.nextLine();
			
			System.out.print("Section: ");
			String section = input.nextLine();
			System.out.println();
			
			student[i] = new Student(name, year, course, section);
		}
		
		
		for(int i = 0; i < student.length; i++) {
			System.out.println();
			System.out.println("STUDENT #" +(i+1));
			student[i].studentInfo();
		}
		
		input.close();
	}
	
}


 