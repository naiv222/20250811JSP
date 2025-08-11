package sec01.exam01;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ArrayListEx {
	

	public static void main(String[] args) {
		
		ArrayList<Student> st = new ArrayList<Student>();
		Scanner scan = new Scanner(System.in);
		for (int i = 0; i<3; i++) {
			System.out.println("학생" + (i+1) + " 학번: ");
			String sno = scan.nextLine();
			System.out.println("학생" + (i+1) + " 이름: ");
			String name = scan.nextLine();
			System.out.println("학생" + (i+1) + " 성별: ");
			String gender = scan.nextLine();
			
			st.add(new Student(sno, name, gender));
		}

		for(Student stu : st) {
			System.out.println(stu);
		}
		
		
//		List<String> list = new ArrayList<String>();
//		list.add("홍");
//		list.add("김");
//		list.add("이");
//		list.add("박");
//		list.add("최");
//		for(String str : list) {
//			System.out.println(str);
//		}
		
	}

}
