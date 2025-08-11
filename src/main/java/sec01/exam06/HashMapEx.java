package sec01.exam06;

import java.util.HashMap;
import java.util.Map;

public class HashMapEx {
	public static void main(String[] args) {
		Map<String, Integer> map = new HashMap<String, Integer>();
		map.put("홍", 100); // (key, value) 값을 HashMap에 넣음
		map.put("김", 200);
		map.put("박", 300);
		
		int value = map.get("김"); //map에서 get함 key가 "김"인 value를
	}
}
