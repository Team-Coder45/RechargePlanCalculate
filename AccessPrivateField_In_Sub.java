package inheritance.medium.program;

class Ssuper{
	private int x;
	private int y; 
	
	
	public void print(int x,int y){
		this.x=x;
		this.y=y;
	}
	public int getX() {
		return this.x;
	}
	public int getY() {
		return this.y;
	}
}
class Sub extends Ssuper{
	public void getSuperFields() {
		IO.println("access private field x : "+getX());
		IO.println("access private field y :"+super.getY());
	}
}

public class AccessPrivateField_In_Sub {

	public static void main(String[] args) {
      Sub s = new Sub();
      s.print(200, 100);
      s.getSuperFields();
      
     
	}

}
