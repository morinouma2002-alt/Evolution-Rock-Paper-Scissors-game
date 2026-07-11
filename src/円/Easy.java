package 円;
import java.util.Random;
import java.util.Scanner;

public class Easy {
	
	String [] hand;

	public  void print(Scanner sc,Random rand,String[] hand) {
		this.hand=hand;
		int n1=rand.nextInt(3);
		System.out.println("\nCPUの手"+hand[n1]);
		
		System.out.println("じゃんけんの手を選んでください");
		for(int i=0;i<hand.length;i++) {
			System.out.println(i+":"+hand[i]);
		}
		
		System.out.println("番号を入力:");
		int n =sc.nextInt();
		System.out.println("番号を入力:"+n);
		
		if(n1==0&&n==1) {
			n=2;
		}else if(n1==1&&n==2) {
			n=0;
		}else if(n1==2&&n==0) {
			n=1;
		}
		
		System.out.println("あなたの手:"+hand[n]);
		System.out.println("\nCPUの手"+hand[n1]);
		
		System.out.println("\nあなたの勝ち");
		System.out.println("ゲームを終了します");
	    
	}
}
