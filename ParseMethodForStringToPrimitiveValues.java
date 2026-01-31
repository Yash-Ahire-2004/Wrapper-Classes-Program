package wrapperClassesProgram;

public class ParseMethodForStringToPrimitiveValues {
	public static void main(String[] args) {

		String s1 = "150000";
		int a = Integer.parseInt(s1);
		System.out.println(a);

		String s2 = "false";
		boolean b = Boolean.parseBoolean(s2);
		System.out.println(b);

		String s3 = "Yash";
		char c = s3.charAt(0);
		System.out.println(c);
	}
}