package java_application;

class Student{
	String name;
	int rollno;
	int age;
	String email;
	
	void Student1(String name,int rollno, int age,String email) {
		System.out.println("Name:"+name);
		System.out.println("Rollno:"+rollno);
		System.out.println("Age:"+age);
		System.out.println("Email:"+email);
	}
	public class class1{
		public static void main(String[]args) {
			Student s1=new Student();
			s1.Student1("Jebisha",59,20,"jebishajemi@gmail.com");
		}
	}

}
