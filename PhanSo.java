import java.util.Scanner;

public class PhanSo {
	int tu;
	int mau;
	PhanSo()//tao contructor gan tu=0 va mau=1
	{
		tu=0;
		mau=1;
	}
	PhanSo(int ts,int ms)//tao contructor co tu va mau cho trong tham so
	{
		this.tu=ts;
		this.mau=ms;
	}
	PhanSo cong(PhanSo ps2)//phuong thuc cong hai phan so
	{
		int tumoi= this.tu*ps2.mau+this.mau*ps2.tu;//quy đồng và cộng tử số
		int maumoi= this.mau*ps2.mau;//quy đồng mẫu số
		return new PhanSo(tumoi,maumoi);//tạo một đối tượng phân số mới để trả về kêt quả phép toán
	}
	PhanSo tru(PhanSo ps2)//Phương thức tru 2 phan so
	{
		int tumoi= this.tu*ps2.mau-this.mau*ps2.tu;//Quy đồng và trừ tử số
		int maumoi= this.mau*ps2.mau;//Quy đồng mẫu số
		return new PhanSo(tumoi,maumoi);//tạo đối tượng mới và trả về kết quả phép tính
	}
	PhanSo nhan(PhanSo ps2)//phương thức nhân 2 phân số
	{
		int tumoi = this.tu*ps2.tu;//Nhân tử số
		int maumoi = this.mau*ps2.mau;//Nhân mẫu số
		return new PhanSo(tumoi,maumoi);//tạo đối tượng mới trả về kết quả
	}
	boolean bangNhau(PhanSo ps2)//phương thức so sánh phân số
	{
		return this.tu*ps2.mau == this.mau*ps2.tu;
	}
	void hienthi()//phương thức hiển thị phân số
	{
		System.out.print(this.tu + "/" + this.mau);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
//		PhanSo a = new PhanSo(3,5);//Tạo đối tượng phân số a
//		PhanSo b = new PhanSo(4,6);//Tạo đối tương phân số b
//		//phép công 2 phân số
//		a.hienthi();System.out.print(" + ");b.hienthi();System.out.print(" = ");a.cong(b).hienthi();
//		System.out.println();
//		//phép trừ hai phân số
//		PhanSo tru = b.tru(a)//tạo đối tượng phân số lưu trữ kết quả phep tru
//;		b.hienthi();System.out.print(" - ");a.hienthi();System.out.print(" = ");tru.hienthi();
//		System.out.println();
//		//phép nhân phân số
//		a.hienthi();System.out.print(" * ");b.hienthi();System.out.print(" = ");a.nhan(b).hienthi();
//		System.out.println();
//		//so sánh 2 phân số bằng nhau
//		if(a.bangNhau(b))
//		{
//			System.out.println("Hai phân số bằng nhau");
//		}
//		else
//		{
//			System.out.println("Hai phân số không bằng nhau");
//		}
		
		
		//thêm chức năng nhập phân số từ bàn phím 
		//nhập phấn số thứ nhất 
		System.out.println("Nhập phân số thứ nhất:");
		System.out.println("Nhập tử số: ");
		int tu1 = sc.nextInt();
		int mau1;
		do {
			System.out.println("Nhập mẫu số khác 0:");
			mau1 = sc.nextInt();
		}while(mau1 == 0);
		PhanSo ps1 = new PhanSo(tu1,mau1);
		
		//nhập phân số thứ 2
		System.out.println("Nhập phân số thứ hai:");
		System.out.println("Nhập tử số: ");
		int tu2 = sc.nextInt();
		int mau2;
		do {
			System.out.println("Nhập mẫu số khác 0:");
			mau2 = sc.nextInt();
		}while(mau2 == 0);
		PhanSo ps2 = new PhanSo(tu2,mau2);
		
		//tổng 2 phân số
		System.out.println("==================");
		ps1.hienthi();System.out.print(" + ");ps2.hienthi();System.out.print(" = ");ps1.cong(ps2).hienthi();
		System.out.println();
		ps1.hienthi();System.out.print(" - ");ps2.hienthi();System.out.print(" = ");ps1.tru(ps2).hienthi();
		System.out.println();
		ps1.hienthi();System.out.print(" * ");ps2.hienthi();System.out.print(" = ");ps1.nhan(ps2).hienthi();
		
	}

}
