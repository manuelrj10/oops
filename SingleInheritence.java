package oops;
class mobile{
	int model=1233;
	int ram=3;
	int storage=5;
	int cam=3;
	
	
}
class vivo extends mobile{
	String brand="promax";
	String purachseFrom="kochi";	
}

public class SingleInheritence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		vivo v=new vivo();
		System.out.println(v.model);
		System.out.println(v.ram);
		System.out.println(v.storage);
		System.out.println(v.cam);
		System.out.println(v.brand);
		System.out.println(v.purachseFrom);
		

	}

}
