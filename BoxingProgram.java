package wrapperClassesProgram;

public class BoxingProgram {
	public static void main(String[] args) {

		int a = 18;
		Integer i = Integer.valueOf(a);
		System.out.println(i);

		Boolean b = Boolean.valueOf(true);
		System.out.println(b);

		char c = 'Y';
		Character j = Character.valueOf(c);
		System.out.println(j);

		double d = 78.30;
		Double k = Double.valueOf(d);
		System.out.println(k);
	}
}