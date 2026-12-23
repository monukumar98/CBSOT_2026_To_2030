package Lec31;

public class Person {

	private String name = "Kaju";
	private int age = 22;

//	public Person() {
//		// TODO Auto-generated constructor stub
//	}
//	public Person(String name) {
//		// TODO Auto-generated constructor stub
//	}
	public Person(String name, int age) {
		// TODO Auto-generated constructor stub
		this.name = name;
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		if(age<0 || age>60) {
			return;
		}
		this.age = age;
	}

}
