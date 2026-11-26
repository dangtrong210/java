import java.util.Scanner;
public class Phanso {
	private int tuso, mauso;
	public Phanso() {
		tuso=0;
		mauso=1;
	}
	public Phanso(int tuso, int mauso) {
		this.mauso=mauso;
		this.tuso=tuso;
	}
	public void setTuso(int tuso) {
		this.tuso=tuso;
	}
	public void setMauso(int mauso) {
		this.mauso=mauso;
	}
	public int getTuso() {
		return tuso;
	}
	public int getMauso() {
		return mauso;
	}
	
	public void nhap(Scanner ip) {
		System.out.print("Nhap tu so:");
		tuso=ip.nextInt();
		System.out.print("Nhap mau so:");
		mauso=ip.nextInt();
	}
	
	
	public int ucln(int a,int b) {
		a=Math.abs(a);
		b=Math.abs(b);
		while (b!=0) {
			int temp=b;
			b=a%b;
			a=temp;
		}
		return a;
	}
	
	public void rutgon(int tu,int mau) {
		if (mau==0) {
			System.out.println("Mau khong duoc bang khong");
			return;
		}
		int i=ucln(tu,mau);
		this.tuso=tu/i;
		this.mauso=mau/i;
	}
	
	public void xuat() {
		rutgon(tuso,mauso);
		System.out.println("Phan so da nhap la: "+tuso+"/"+mauso);
	}
	public void tong(int tu1,int tu2,int mau1,int mau2) {
		int t,m;
		if (mau1==mau2) {
			t=tu1+tu2;
			m=mau1;
			rutgon(t,m);
			System.out.println("Tong 2 phan so la: "+tuso+"/"+mauso);
		}else {
			t=tu1*mau2+tu2*mau1;
			m=mau1*mau2;
			rutgon(t,m);
			System.out.println("Tong 2 phan so la: "+tuso+"/"+mauso);
		}
	}
	
	public void hieu(int tu1,int tu2,int mau1,int mau2) {
		int t,m;
		if (mau1==mau2) {
			t=tu1-tu2;
			m=mau1;
			rutgon(t,m);
			System.out.println("Hieu 2 phan so la: "+tuso+"/"+mauso);
		}else {
			t=tu1*mau2-tu2*mau1;
			m=mau1*mau2;
			rutgon(t,m);
			System.out.println("Hieu 2 phan so la: "+tuso+"/"+mauso);
		}
	}
	
	public void nhan(int tu1,int tu2,int mau1,int mau2) {
		rutgon(tu1*tu2,mau1*mau2);
		System.out.println("Tich 2 phan so la: "+tuso+"/"+mauso);
	}
	
	public void chia(int tu1,int tu2,int mau1,int mau2) {
		rutgon(tu1*mau2,tu2*mau1);
		System.out.println("Chia 2 phan so la: "+tuso+"/"+mauso);
	}
}
