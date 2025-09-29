
public class Exp9_Petshop {
	public static void main(String[]args) {
		Exp9_CatState neko = new Exp9_CatState();
		Exp9_CatState neko2 = new Exp9_CatState();
		
		neko.age = 1;
		neko.kind = "nora";
		neko.ketueki = 'b';
		
		System.out.println(neko.age);
		System.out.println(neko.kind);
		System.out.println(neko.ketueki);
		System.out.println(neko.age);
		
		neko2.age =15;
		System.out.println(neko2.age);
		
		
		
	}
	

}
