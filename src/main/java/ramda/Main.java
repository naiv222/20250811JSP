package ramda;

public class Main {

	public static void main(String[] args) {
//		FunctionalInterf fi = new FunctionalInterf() { // 재정의 필수 생성자를 못 만들게 해 버림 
//			
//			@Override
//			public void anyMethod() { // 익명의 자식 개체 생성
//				System.out.println("anyMethod()");
//				
//			}
//		};
//		
//		fi.anyMethod();

		
		FunctionalInterf fi = () -> { // 람다식
			System.out.println("anyMethod()");
		};
		
		fi.anyMethod();

	}

}
