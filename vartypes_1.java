public class vartypes_1{
	//static variable (class variable)
	static int c=30;
	//instance variable
	int a=20;
	public static void main(String args[]){
		//creating an object toaccess instance variable
		vartypes_1 vt=new vartypes_1();
		//local variable
		int b=10;
		//printing instance variable
		System.out.println(vt.a);
		//printing local variable
		System.out.println(b);
		//printing static variable
		System.out.println(c);
	}
}