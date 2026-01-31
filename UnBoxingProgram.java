package wrapperClassesProgram;

public class UnBoxingProgram {
	public static void main(String[] args) {

		Integer obj1 = new Integer(56);
		int i = obj1.intValue();
		System.out.println(i);

		Boolean obj2 = new Boolean(false);
		boolean b = obj2.booleanValue();
		System.out.println(b);

		Character obj3 = new Character('Y');
		char c = obj3.charValue();
		System.out.println(c);
	}
}