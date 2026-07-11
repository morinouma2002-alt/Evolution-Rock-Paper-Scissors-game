package 円;

import java.util.Random;
import java.util.Scanner;

public class Normal {
	
	boolean found =false;

	public  void print(Scanner sc,Random rand,String[] hand) {//なぜstaticにしたらエラー出るのか調べる　メソッド
		System.out.println("じゃんけんの手を選んでください");
		for(int i=0;i<hand.length;i++) {
			System.out.println(i+":"+hand[i]);
		}
		System.out.println("番号を入力");
		int n =sc.nextInt();
		System.out.println("番号を入力:"+n);
		
		System.out.println("あなたの手:"+hand[n]);
		int n1=rand.nextInt(3);
		System.out.println("CPUの手:"+hand[n1]);
		
		if(n!=n1) {
			if(n==0&&n1==1) {
				System.out.println("あなたの勝ちです");
				System.out.println("ゲームを終了します");
				return;
			}else if(n==1&&n1==2) {
				System.out.println("あなたの勝ちです");
				System.out.println("ゲームを終了します");
				return;
			}else if(n==2&&n1==0) {
				System.out.println("あなたの勝ちです");
				System.out.println("ゲームを終了します");
				return;
			}else if(n1==0&&n==1) {
				System.out.println("CPUの勝ちです");
				System.out.println("ゲームを終了します");
				return;
			}else if(n1==1&&n==2) {
				System.out.println("CPUの勝ちです");
				System.out.println("ゲームを終了します");
				return;
			}else if(n1==2&&n==0) {
				System.out.println("CPUの勝ちです");
				System.out.println("ゲームを終了します");
				return;
			}
			
		}
		
		if(n==n1) {
			found=true;
		}
		
		if(found) {
		while(n==n1) {
			System.out.println("あいこです");
			System.out.println("もう一度じゃんけんをします");
			for(int i=0;i<hand.length;i++) {
				System.out.println(i+":"+hand[i]);
			}
			System.out.println("番号を入力");
			 n =sc.nextInt();
			System.out.println("番号を入力:"+n);
			System.out.println("あなたの手:"+hand[n]);
			 n1=rand.nextInt(3);
			System.out.println("CPUの手:"+hand[n1]);
		}
		}
		
		if(n==0&&n1==1) {
			System.out.println("あなたの勝ちです");
			System.out.println("ゲームを終了します");
			return;
		}else if(n==1&&n1==2) {
			System.out.println("あなたの勝ちです");
			System.out.println("ゲームを終了します");
			return;
		}else if(n==2&&n1==0) {
			System.out.println("あなたの勝ちです");
			System.out.println("ゲームを終了します");
			return;
		}else if(n1==0&&n==1) {
			System.out.println("CPUの勝ちです");
			System.out.println("ゲームを終了します");
			return;
		}else if(n1==1&&n==2) {
			System.out.println("CPUの勝ちです");
			System.out.println("ゲームを終了します");
			return;
		}else if(n1==2&&n==0) {
			System.out.println("CPUの勝ちです");
			System.out.println("ゲームを終了します");
			return;
		
		
		
	}
}
}