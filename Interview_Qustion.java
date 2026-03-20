package inheritance.medium.program;

class Super{
	private int x=100;
	
	Super(){
		print();
	}
	public void print() {
		IO.println("print super class method "+x);
	}
}
class sub extends Super{
	private int x=100;
	
	public void print() {
		IO.println("print sub class method "+x);
	}
}


public class Interview_Qustion {

	public static void main(String[] args) {
       new sub();
	}

}
