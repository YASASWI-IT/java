public class ITC
{
	//instance variable
	String name;
	
	void details(int rollno)
{
		
		System.out.println("rollno:"+rollno);
	}
	void display()
{
		System.out.println("name:"+name);
	}
	public static void main(String args[])
{
	ITC it=new ITC();
	it.name="sjkbgs";
	it.details(1234);
	it.display();
ITC it1=new ITC();
		it1.name="yash";
		it1.details(11111);
		it1.display();
		
	}
}
		
		
		
	
	