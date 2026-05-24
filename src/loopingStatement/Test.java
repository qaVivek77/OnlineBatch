package loopingStatement;

import accessSpecifier.PublicMethod;

public class Test extends PublicMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		PublicMethod pm = new PublicMethod();
		
//		pm.m1(); // here we can access public method even outside the package also.
		
//		pm.m2(); // private method can not access out side the package.
//		pm.m3(); // protected method can not access out side the package.
		
//		pm.m4(); // default method can not access out side the package.
		
		Test t =new Test();
		t.m3(); // so we can access protected method out side the package if call using child object.
		
	}

}
