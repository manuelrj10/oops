package oops;
class gfather{
	String gname="simon";
}
class father extends gfather{
	String fname="rajesh";
}
class child extends father{
	String cname="manuel";
}

public class MultiLevelInheritnece {
	static void greeting() {
		System.out.println("hello boss,\n here is your family line");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		child c=new child();
		greeting();
		System.out.println("child name "+c.cname);
		System.out.println("father name "+c.fname);
		System.out.println("grandfather name "+c.gname);
		

	}

}
