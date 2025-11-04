package mypack;

public class student {
    // Instance variables
	int roll_No;
	String name;
	String course;
	//Static variables
	static String college_Name="AVNIET";
	
	public void print()
	{
		String msg="TNSIF Student";
		System.out.println("The Student details are "+" "+ roll_No +" "+ name +" "+ college_Name +" "+ msg);
	}
}