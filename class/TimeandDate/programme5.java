//WAP to accept the date and check which day it falls

// import java.time.*;
// import java.util.*;
// // class programme5
// // {
// // 	public static void main(String arg[])
// // 	{
// // 		Scanner sc=new Scanner(System.in);
// // 		String s=sc.nextLine();
// // 		LocalDate d=LocalDate.parse(s);
// // 		DayOfWeek day=d.getDayOfWeek();
// // 		System.out.println("Date is : "+d);
// // 		System.out.println("Day is : "+day);
// // 	}
// // }



//WAP to check today is SUNDAY or not
// import java.time.*;
// class lpu
// {
// 	public static void main(String arg[])
// 	{
// 		LocalDate d=LocalDate.now();
// 		DayOfWeek day=d.getDayOfWeek();
// 		if(day==DayOfWeek.SUNDAY)
// 		{
// 			System.out.println("Today is Sunday");
// 		}
// 		else
// 		{
// 			System.out.println("Today is Not Sunday");
// 		}
// 	}
// }


//check which dayofweek,which dayofmonth and which dayofyear

import java.time.*;
class lpu
{
	public static void main(String arg[])
	{
		LocalDate d=LocalDate.of(2026,10,30); 
		System.out.println(d.getDayOfWeek());
		int mm=d.getDayOfMonth();
		System.out.println(mm);
		System.out.println(d.getDayOfYear());
		System.out.println(d.getYear());
		System.out.println(d.getMonth());
	}
}





