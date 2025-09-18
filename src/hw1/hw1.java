package hw1;

public class hw1 {
	public static void main(String[]args) {
		//和積運算
		int a =12,b =6;
		System.out.println("和為:"+ (a+b));
		System.out.println("積為:"+ a*b);
		System.out.println();
		
		//雞蛋運算
		int eggs = 200;
		int eggs1 = eggs/12;
		int eggs2 = eggs%12;
		System.out.println("200顆雞蛋為"+eggs1+"打又"+eggs2+"顆雞蛋"+"\n");
		
		//時間換算
		int sum = 256559;
		int day = sum/86400;
		int hours = (sum%86400) /3600;
		int min = (sum%3600) / 60;
		int sec = sum%60;
		System.out.println("256559秒為"+day+"天"+hours+"小時"+min+"分"+sec+"秒"+"\n");
		
		//面積周長計算
		final double PI = 3.14;
		int radius = 5;
		double area = PI * Math.pow(radius,2),prt = 2 * PI * 5;
		System.out.println("圓面積 = "+area);
		System.out.printf("圓周長 = %.1f%n ",prt);
		System.out.println();
		
		//利息計算  FV = PV(1 + i)^n  PV=本金 i=利率 n=年
		int PV = 1500000, n=10;
		double i = 0.02,FV = PV*Math.pow(1+i, n);;
		System.out.printf("10年後的本金+利息=%.1f元%n ",FV);
		System.out.println();
		
		//運算式結果表示
		System.out.println(5+5);    //5+5=10因為兩個5都是整數所以可以做相加
				
		System.out.println(5+'5');  //5+'5'=58因為字元的5相對應的Unicode碼為53相加後為58
		
		System.out.println(5+"5");  //5+"5"=55因為雖然前者是整數但後者為字串,而運算式+的兩邊只要有字串則會自動轉換為字串+字串
	}
}
