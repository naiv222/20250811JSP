package ramda;

public class FacTest {
	
	int fac(int x) {
		if (x==1) {
			return 1;
		} else {
			return x * fac(x-1);
		}
	}
	
	int fac4(int z) {
		for (int i = 0; i<z; i++) {
			
		}
	}
	
	int fac2(int x) {
		return x == 1 ? 1 : x * fac2(x-1);
	}
	
	Factorial fac3 = (y) -> {return y == 1 ? 1 : y * fac3.factorial(y-1);};
	
	public static void main(String[] args) {
		FacTest ft = new FacTest();
		System.out.println(ft.fac(5));
	}
}
