package quiz2;

import java.util.HashMap;
import java.util.Map;

import quiz.Student;

public class Quiz2 {
	public static void main(String[] args) {
		Map<Student, Integer> map = new HashMap<Student, Integer>();
		map.put(new Student("1234", "홍", "남"), 100);
		map.put(new Student("4567", "박", "여"), 200);
		map.put(new Student("1234", "홍1", "남"), 70);
		
		System.out.println(map.get(new Student("1234", "홍1", "70")));
	}
}
