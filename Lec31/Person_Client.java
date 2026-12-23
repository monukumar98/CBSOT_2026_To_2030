package Lec31;

public class Person_Client {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Person p = new Person("Shiva", 27);
//		System.out.println(p.name);
//		System.out.println(p.age);
		p.setName("Arpit");
		System.out.println(p.getName());
		p.setAge(90);
		System.out.println(p.getAge());
	//	Person p1= new Person();

	}

}
