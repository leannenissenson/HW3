package il.ac.tau.cs.software1.riddle.c;

/**
 * Question 9: change only the signatures of the methods and the declarations of the fields.
 * Do not change the code inside the methods, the names of the methods, or the value of k.
 */
public class A {
	
	private static int k = 1; //Added static 
	private static int l; // Added static 
	
	public A(int l) {
		this.l=l;
	}
	
	public int getK() {
		return k;
	}
	
	public int getL() {
		return l;
	}

	public static int getFirst() { //Made static 
		System.out.println("001");
		return 1;
	}
	
	public static int getFirst(int i) { //Made public
		System.out.println("002");
		return -10;
	}

	public static double getSecond() { //Made public too 
		System.out.println("003");
		return 1;
	}
	
	public static int getSecond(int i) {
		System.out.println("004");
		return l+i;
	}

	public static int getThird() { // Made static 
		System.out.println("005");
		return l;
	}

	public static int getThird(int i) { // Changed short to int made static 
		System.out.println("006");
		return k;
	}
	
	public static int getForth() { //Made public 
		System.out.println("007");
		return getForth(0);
	}
	
	public static int getForth(int i) {
		System.out.println("008");
		return l+i;
	}

}
