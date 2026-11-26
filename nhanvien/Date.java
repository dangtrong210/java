import java.util.Scanner;
public class Date {
	private int day, month;
	private int year;
	public Date() {
		this.day=1;
		this.month=1;
		this.year=1900;
	}
	public Date(int day,int month,int year) {
		this.day=day;
		this.year=year;
		this.month=month;
	}
	
	public void nhap(Scanner ip) {
		while(true) {
			System.out.print("+ Nhap ngay: ");
			int d=ip.nextInt();
			System.out.print("+ Nhap thang: ");
			int m=ip.nextInt();
			System.out.print("+ Nhap nam: ");
			int y=ip.nextInt();
			if(isValidDate(day,month,year)) {
				this.day=d;
				this.year=y;
				this.month=m;
				break;
			}else {
				System.out.print("\nNgay/thang/nam khong hop le");
			}
		}
	}
	
	
	public static boolean isLeapYear(int year) {
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }
	public static int daysInMonth(int month, int year) {
        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                return 31;
            case 4:
            case 6:
            case 9:
            case 11:
                return 30;
            case 2:
                return isLeapYear(year) ? 29 : 28;
            default:
                return 0;
        }
    }

    public static boolean isValidDate(int day, int month, int year) {
        if (year <= 0 || month < 1 || month > 12) {
            return false;
        }
        int maxDay = daysInMonth(month, year);
        return day >= 1 && day <= maxDay;
    }
	
	public void xuat() {
		System.out.print(day+"/"+month+"/"+year);
	}
	
	public int getDay() {
		return day;
	}
	public int getMonth() {
		return month;
	}
	public int getYear() {
		return year;
	}
	
	public void setDay(int day) {
		this.day=day;
	}
	public void setMonth(int month) {
		this.month= month;
	}
	public void setYear(int year) {
		this.year=year;
	}
}
