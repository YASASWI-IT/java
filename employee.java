public class employee{
	String name;
	float salary;
	void details(){
		System.out.println("employee name:"+name);
		System.out.println("employee salary:"+salary);
	}
public static void main(String args[]){
	employee yashu=new employee();
	yashu.name="yasaswi";
	yashu.salary=100000f;
	yashu.details();
}
}
