package 円;
import java.util.Random;
import java.util.Scanner;

public class Hard {

	public  static void print(Scanner sc,Random rand,String[]hand) {//static つけないとエラー　チェック
		System.out.println("じゃんけんの手を選んでください");
		for(int i=0;i<hand.length;i++) {
			System.out.println(i+":"+hand[i]);
		}
		int count=0;
		int fighter =rand.nextInt(3)+2;
		
		while(count!=fighter) {
			boolean found=false;
			System.out.println("\n番号を入力");
			int n =sc.nextInt();
			System.out.println("番号を入力:"+n);
			System.out.println("あなたの手:"+hand[n]);
			int n1=rand.nextInt(3);
			
			if(n==n1) {
				found=true;
			}else {
				if(n==0) {
					n1=0;
				}else if(n==1) {
					n1=1;
				}else if(n==2) {
					n1=2;
				}
			}
			
			if(found) {
				System.out.println("\nあなたの手:"+hand[n]);
				System.out.println("CPUの手:"+hand[n1]);
				System.out.println("あいこです");
				count++;
			}else {
				System.out.println("\nあなたの手:"+hand[n]);
				System.out.println("CPUの手:"+hand[n1]);
				System.out.println("あいこです");
				count++;
			}
			boolean found1 =false;
			
			if(count==fighter) {
				System.out.println("番号を入力");
				int n2 =sc.nextInt();
				System.out.println("番号を入力:"+n2);
				System.out.println("あなたの手:"+hand[n2]);
				int n22=rand.nextInt(3);
				
				if(n2==0&&n22==2) {
					n22=1;
					found1=true;
				}else if(n2==1&&n22==0) {
					n22=2;
					found1=true;
				}else if(n2==2&&n22==1) {
					n22=0;
					found1=true;
				}else if(n2==0&&n22==1) {
					found1=true;
				}else if(n2==1&&n22==2) {
					found1=true;
				}else if(n2==2&&n22==0) {
					found1 =true;
				}else if(n2==0&&n22==0) {
					n22=1;
					found1=true;
				}else if(n2==1&&n22==1) {
					n22=2;
					found1=true;
				}else if(n2==2&&n22==2) {
					n22=0;
					found1=true;
				}
				
				if(found1) {
					System.out.println("\nあなたの手:"+hand[n2]);
					System.out.println("\nCPUの手:"+hand[n22]);
					System.out.println("あなたの勝ち");
				}
			}
		}
		
		
		/*if(n==0) {
			n1=2;
		}else if(n==1) {
			n1=0;
		}else if(n==2) {
			n1=1;
		}
		
		System.out.println("CPUの手:"+hand[n1]);
		System.out.println("CPUの勝ち");
		System.out.println("ゲームを終了します");
		*/
	}
}
