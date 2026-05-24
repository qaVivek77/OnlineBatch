package accessSpecifier;

class person{
	// private variable
	private int age;
	
	// getter method
	public int getAge()
	{
		return age;
	}
	
	// setter method
	public void setAge(int age)
	{
		this.age = age;
	
	}
}
public class Encapsulation {

	public static void main(String[] args) {
		// 

		person vivek = new person();
		
		vivek.setAge(35);
		
		System.out.println("vivek age = "+vivek.getAge());
		
		
	}

}

