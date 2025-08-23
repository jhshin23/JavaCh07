package ch07;
import java.util.Vector;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.ArrayList;

class Person {} //4-(3)

//11-(1) 타입 매개변수는 1개, W
class JGeneric<W> {
	private W x, y;
	public JGeneric(W x, W y) {
		this.x = x;
		this.y = y;
	}
	//11-(3)
	public W first() { return x; }
	//11-(4)
	public W second() { return y; }
	//11-(5)
	public boolean equals() { return x.equals(y); }
}

//12 JClass는 인덱스가 배열 크기보다 작을 때 배열 요소 리턴
class JGenClass<T> {
	public T take(T[] a, int index) {
		if(index >= a.length) {
			System.out.println("인덱스가 범위를 벗어났습니다");
			return null;
		}
		return a[index];
	}
}
public class TheoryQuizCodeSnippet {

	//10번 메서드
	private static int func(HashMap<String, Integer> h) {
		int eSize = h.size();
		return eSize;
	}
	public static void main(String[] args) {
		//4-(1)
		var sv = new Vector<String>();
		//4-(2)
		var h = new HashMap<String, Double>();
		//4-(3)
		var pa = new ArrayList<Person>(10);
		//4-(4)
		var pop = new HashMap<String, Integer>();
		//5의 4번이 틀린 점, 맞는 문법
		Set<Integer> s = Set.of(5);
		Set<String> ss = h.keySet();
		//7, 두 배
		Vector<Integer> v = new Vector<Integer>(3);
		for(int i = 0 ; i < 30 ; i++) {
			v.add(i);
			System.out.println(v.size() + " " + v.capacity());
		}
		
		//8
		ArrayList<String> a = new ArrayList<String>(10);
		for(int i = 0 ; i < 10 ; i++) a.add(null);
		a.addLast("Java");
		System.out.println(a.getLast());
		a.addFirst("C++");;
		System.out.println(a.getFirst());
		System.out.println(a.size()-10);
		System.out.println(a.removeLast());
		
		//9
		Vector<Integer> v9 = new Vector<Integer>();
		for(int i = 0 ; i < 10 ; i++) v9.add(i);
		var it9 = v9.iterator();
		while(it9.hasNext()) {
			System.out.print(it9.next() + " ");
			if(!it9.hasNext()) System.out.println();
		}
		
		//10
		HashMap<String, Integer> hTen = new HashMap<String, Integer>();
		hTen.put("a", 10);
		hTen.put("b", 20);
		System.out.println(func(hTen));
		
		//11-(2)
		var specializedW = new JGeneric<String>("엑스", "엑스");
		System.out.println(specializedW.first());
		System.out.println(specializedW.second());
		System.out.println(specializedW.equals());
		
		//12-(3)
		String [] test = { "가", "나", "다" };
		int wrongIndex = test.length;
		String str = new JGenClass<String>().take(test, wrongIndex);
		System.out.println(str);
		str = new JGenClass<String>().take(test, wrongIndex-1);
		System.out.println(str);
		
	
		
	}

}
