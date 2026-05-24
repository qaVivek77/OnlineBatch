package accessSpecifier;

public class Demo {

	public static void main(String[] args) {
		// 
		
		PublicMethod p =new PublicMethod();
		p.m1(); // we call out side class also public method

	//	p.m2();// we can not access priate method out side class and also out side package.
		
		p.m3(); // we can access protected method outside the class.
		p.m4();// we can access default method outside the class.
	}

}
