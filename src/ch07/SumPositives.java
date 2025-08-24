package ch07;
import java.util.Vector;
import java.util.Scanner;
//Page449, P02, 벡터 활용
public class SumPositives {
	private Vector<Integer> v = new Vector<Integer>();
	
	public void read() {
		Scanner scanner = new Scanner(System.in);
		System.out.print("0이 입력될 때까지 정수 입력>>");
		String input = scanner.nextLine();
		String[] splitInput = input.split(" ");
		for(String s : splitInput) {
			try {
				if(Integer.parseInt(s.trim()) == 0) break;
				v.add(Integer.parseInt(s.trim()));
			}
			catch (NumberFormatException e) {
				System.out.println("숫자가 아닌 입력: \"" + s +"\"은 저장되지 않습니다.");
				continue;
			}
		}
		
		scanner.close();		
	}
	
	public void changeToZero() {
		for(int i = 0 ; i < v.size() ; i++) if(v.get(i) < 0) v.set(i, 0);
	}
	
	public void showAll() {
		for(Integer i : v) System.out.print(i + " ");
		System.out.println();
	}
	
	public int add() {
		int sum = 0;
		for(Integer i : v) if(i>0) sum += i;
		return sum;
	}
	
	public static void main(String[] args) {
		SumPositives sp = new SumPositives();
		sp.read();
		sp.changeToZero();
		System.out.print("음수를 0으로 바꾸면 ");
		sp.showAll();
		System.out.println("양수들의 합은 " + sp.add());
		
	}

}
