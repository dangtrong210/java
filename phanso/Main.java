import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner ip=new Scanner(System.in);
		Phanso p=new Phanso();
		Phanso p1=new Phanso();
		Phanso p2=new Phanso();
		p1.nhap(ip);
		p2.nhap(ip);
		p.tong(p1.getTuso(),p2.getTuso(),p1.getMauso(),p2.getMauso());
		p.hieu(p1.getTuso(),p2.getTuso(),p1.getMauso(),p2.getMauso());
		p.nhan(p1.getTuso(),p2.getTuso(),p1.getMauso(),p2.getMauso());
		p.chia(p1.getTuso(),p2.getTuso(),p1.getMauso(),p2.getMauso());
	}

}
