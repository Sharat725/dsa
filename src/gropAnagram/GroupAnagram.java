package gropAnagram;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class GroupAnagram {
	
	static void group(String[] s) {
		Map<String, List<String>> m=new LinkedHashMap<String, List<String>>();
		for(String x:s) {
			char[] ch=x.toCharArray();
			Arrays.sort(ch);
			String s1=new String(ch);
			m.putIfAbsent(s1, new ArrayList<String>());
			m.get(s1).add(x);
		}
		for(List<String> x:m.values()) {
			System.out.println(x);
		}
	}
	
	public static void main(String[] args) {
		String[] s= {"act","tac","ant","tan","nat","cat","bat"};
		group(s);
	}
}
