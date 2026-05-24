package accessSpecifier;

public class PublicMethod {

	
	public void m1 () {
		System.out.println("public m1 meethod");
	}
	
	 private void m2 ()
	{
		System.out.println("Private m2 method");
	}
	 
	protected void m3 ()
	 {
		 System.out.println("Protected m3 method");
	 }
	
	void m4()
	{
		System.out.println("Default m4 method");
	}
	
	public static void main(String[] args) {
		// 

		PublicMethod pm = new PublicMethod();
		pm.m1(); // public method within the class
		
		
		pm.m2(); // here we can access private method within the class.
		
		pm.m3(); // here we can access protected method ithin the class 
		
		pm.m4(); // here we can access default  method within the class
		
	}

}
