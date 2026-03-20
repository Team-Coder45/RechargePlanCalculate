package inheritance.medium.program;


class School{
	int id;
	private String name;
	public School(int id,String name) {
		this.id=id;
		this.name=name;
	}
	public int id() {
		return this.id;
		
	}
	@Override
	public String toString() {
		return "School [id=" + id + ", name=" + name + "]";
	}
	
	
}
class Student {
	private int id;
	private String name;
	private int age;
	private School s;
	
	public Student(int id,String name,int age,School s){
		this.id=id;
		this.name=name;
		this.age=age;
		this.s=s;
		
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", age=" + age + ", s=" + s + "]";
	}
	
}
public class Aggregation {

	public static void main(String[] args) {
		School s = new School(101,"zilla");
		
		Student s1 = new Student(1,"jaga",21,s);
		IO.println(s1);

	}

}
