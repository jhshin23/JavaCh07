package ch07;
import java.util.Scanner;
import java.util.Vector;

class MinInt {
	private int min;
	
	public boolean inputInt() {
		Scanner scanner = new Scanner(System.in);
		Vector<Integer> vInt = new Vector<Integer>();
		System.out.print("정수 입력(-1이면 입력 끝)>>");
		String input = scanner.nextLine();
		String [] arrInput = input.split(" ");
		for(String a : arrInput) {
			if(a.trim().equals("-1")) break;
			if(a.trim().equals("")) continue;
			try {
				int t = Integer.parseInt(a.trim());
				if(t > 0) vInt.add(t);
			}
			catch (NumberFormatException e) {
				System.out.println("정수 숫자만 입력가능합니다.");
				return false;
			}
		}
		
		if(vInt.isEmpty()) {
			System.out.println("입력이 없습니다.");
			return false;
		}
		min = calcMin(vInt);

		scanner.close();
		return true;
		
	}
	
	private int calcMin(Vector<Integer> vInt) {
		int min = vInt.get(0);
		for(int i = 1 ; i < vInt.size() ; i++) {
			min = Math.min(vInt.get(i), min);
		}
		return min;
	}
	
	public int getMin() {
		return min;
	}
	public void printMin() {
		System.out.println("가장 작은 수는 " + min);
	}
}
public class P01MinimumNum {
	public static void main(String[] args) {
		MinInt mInt = new MinInt();
		while(true) {
			if(mInt.inputInt()) {
				mInt.printMin();
				break;
			}
			else continue;
		}
	}
}
