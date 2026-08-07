package ArrayOfObjects;

public class Student {

	private String name;
	private int year;
	private String course;
	private String section;
	
	Student(String name, int year, String course, String section){
		this.name = name;
		this.year = year;
		this.course = course;
		this.section = section;
	}
	
	void studentInfo() {
		System.out.println("Name: " + name);
		System.out.println("Year: " + year);
		System.out.println("Course: " + course);
		System.out.println("Section " + section);
		System.out.println();
	}
	
}
	

