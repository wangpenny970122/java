package tw.pinhan.javaproject.flowcontrol;

public class TextifelseifEx1 {

	public static void main(String[] args) {
		int month=2;
		int year=2026;
		
		if(month==1 ||month==3 ||month==5 ||month==7 ||month==8 ||month==10 ||month==12) {
			System.out.println(year+" "+month +" has 31 days");
		}else if(month==4 ||month==6 ||month==9 ||month==11) {
			System.out.println(year+"/"+month +" has 30 days");
		}else if(month==2) {
			//...leap year
			if((year%4==0 && year%100!=0) || (year%400==0)) {
				System.out.println(year+"/"+month +" is leap year has 29 days");
			}else {
				System.out.println(year+"/"+month +" isn't leap year has 28 days");
					
				}
			//System.out.println(month +" has 28 or 29 days");
		}else {
			System.out.println("Invalid month");	
		}
		System.out.println("finish");

	}

<<<<<<< HEAD
}
=======
}
>>>>>>> e2bb063c558ecfd2fe6e14cc7afada0dc7eba59e
