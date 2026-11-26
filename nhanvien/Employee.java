import java.util.Scanner;
public class Employee extends Date{
	private String lastName,firstName;
	Date birthDate;
	Date hireDate;
	public Employee() {
		this.lastName="";
		this.firstName="";
		this.birthDate=new Date();
		this.hireDate=new Date();
	}
	public Employee(String lastName,String firstName,Date birthDate,Date hireDate) {
		this.lastName=lastName;
		this.firstName=firstName;
		this.birthDate=birthDate;
		this.hireDate=hireDate;
	}
	
	public void nhap(Scanner ip) {
		System.out.print("Nhap ho: ");
		lastName=ip.nextLine();
		System.out.print("Nhap ten: ");
		firstName=ip.nextLine();
		System.out.println("\nNhap sinh nhat:");
		this.birthDate=new Date();
		this.birthDate.nhap(ip);
		System.out.println("\nNhap ngay vao lam:");
		this.hireDate=new Date();
		this.hireDate.nhap(ip);
	}
	
	public void xuat() {
		System.out.print("\nHo va ten: "+lastName+" "+firstName);
		System.out.print("\nSinh nhat: ");
		birthDate.xuat();
		System.out.print("\nNgay vao lam: ");
		hireDate.xuat();
	}
	
	public String getlastName() {
		return lastName;
	}
	public String getfirstName() {
		return firstName;
	}
	public Date gethireDate() {
		return hireDate;
	}
	public Date getbirthDate() {
		return birthDate;
	}
	
	public void setlastName(String lastName) {
		this.lastName=lastName;
	}
	public void setfirstName(String firstName) {
		this.firstName=firstName;	}
	public void setbirthDate(Date birthDate) {
		this.birthDate=birthDate;
	}
	public void sethireDate(Date hireDate) {
		this.hireDate=hireDate;
	}
}
