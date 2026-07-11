package 円;
import java.util.Scanner;

public class Found {
	
	public static int print(Scanner sc) {
		System.out.println("難易度を選択してください");
		System.out.println("1:めちゃよわい");
		System.out.println("2:ふつう");
		System.out.println("3:めちゃつよい");
		System.out.println("番号を入力:");
		int x =sc.nextInt();
		System.out.println("番号を入力:"+x);
		
		return x;
	}
}
