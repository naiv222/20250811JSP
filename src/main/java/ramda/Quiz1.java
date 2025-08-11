package ramda;

public class Quiz1 {

	public static void main(String[] args) {
		int x = 10;
		int y = 30;
		if (x>y) {
			System.out.println("true");
		} else {
			System.out.println("false");
		}

		boolean z = ( x>y ? true : false );
		System.out.println(z);
		
		GreaterThan gt = (a, b) -> {
			if (a>b) {
				return true;
			} else {
				return false;
			}
		};
		
		System.out.println(gt.result(10, 30));
		
		GreaterThan gt2 = (c, d) -> c > d ? true : false;
		
		GreaterThan gt3 = new GreaterThan() {
			
			@Override
			public boolean result(int e, int f) {
				
				return e > f ? true : false;
			}
		};
		
	}
	

}
