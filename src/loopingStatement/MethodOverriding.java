package loopingStatement;

class shape{
	
	void display()
	{
		System.out.println("A shape");
	}	
}
class triangle extends shape{
	
	void display() {
		System.out.println("I am triangle");
	}
}

public class MethodOverriding {

	public static void main(String[] args) {
		// 
		
		shape obj;
		obj= new triangle(); // up casting
		obj.display();
		obj = new shape();
		obj.display();
		
		
		
		
	}

}
