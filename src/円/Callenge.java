package 円;
import java.util.Random;
import java.util.Scanner;

public class Callenge {
	
	public static Random rand =new Random();
	boolean found=false;
	public static String [] hand = {"グー","チョキ","パー"};

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		Found f =new Found();
		int cpuStrength=f.print(sc);
		
		if(cpuStrength==1) {
			Easy easy =new Easy();
			easy.print(sc,rand,Callenge.hand);
			
		}else if(cpuStrength==2) {
			Normal normal =new Normal();
			normal.print(sc,rand,Callenge.hand);
			
		}else if(cpuStrength==3) {
			Hard hard =new Hard();
			Hard.print(sc,rand,Callenge.hand);
		}
		
		
	}
}