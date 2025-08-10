package Buoi10;

import java.sql.Time;
import java.util.Scanner;

public class sinh_vien {
	static int soluong;
	String hoten;
	String maSV;
	double diemLT;
	double diemTH;
	double diemTB;
	boolean kq;
	public sinh_vien(){
		soluong++;
		if(soluong>=10)
		{
			maSV="0"+soluong+"_23CT";
		}
		else {
			maSV= "00"+soluong+"_23CT";
		}
	}
	void nhapTT()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhap ten sinh vien:");
		hoten=sc.next();
//		System.out.println("Nhap ma sinh vien:");
//		maSV=sc.next();
		System.out.println("Nhap diem li thuyet:");
		diemLT=sc.nextDouble();
		System.out.println("Nhap diem thuc hanh:");
		diemTH=sc.nextDouble();
		diemTB =(diemLT+diemTH)/2;
		if(diemTB >=4)
		{
			kq= true;
		}
		else {
			kq=false;
		}
				
	}
	void inTT()
	{
		System.out.print("Ho va ten: "+hoten+"\n"+"Ma SV: "+maSV+"\n"+"Diem lT: "+diemLT+"\n"+
				"Diem TH: "+diemTH+"\n"+"Diem TB: "+diemTB+"\n"+ "Ket qua: ");
		if(kq)
		{
			System.out.println("Dat");
		}
		else
		{
			System.out.println("Rot");
		}
	}
	
	
	//tìm và trả về mảng sinh viên có tên là name
	static sinh_vien[] timkiem(String name, sinh_vien []m)
	{
		sinh_vien []kq = new sinh_vien[soluong];
		int id=0;
		for(int i=0 ; i <soluong;i++)
		{
			if(m[i].hoten.equals(name))//kiểm tra tên có bằng nhau hay không
			{
				kq[id]=m[i];//nếu tên bằng nhau thì đẩy phân tử vaò mảng kết quả
				id++;//tăng chỉ số kết quả mảng
			}
				
		}
		return kq;
	}
	//Tìm và trả về mang sinh viên có dtb lơn hơn hoặc bằng dtb
	static sinh_vien[] timkiem1(double dtb,sinh_vien []n)
	{
		sinh_vien []kq1 = new sinh_vien[soluong];
		int id=0;
		for(int i=0 ; i <soluong;i++)
		{
			if(n[i].diemTB>=dtb)
			{
				kq1[id]=n[i];
				id++;
			}
				
		}
		return kq1;
	}
	//Tìm và trả về mảng sinh vien có diemtb bé hơn dtb
	static sinh_vien[] timkiem2(double dtb,sinh_vien []t)
	{
		sinh_vien []kq2 = new sinh_vien[soluong];
		int id =0;
		for(int i=0 ; i<soluong ; i++)
		{
			if(t[i].diemTB< dtb)
			{
				kq2[id] = t[i];
				id++;
			}
		}
		return kq2;
	}
	// Sap xep cac mang theo chieu tang dan dtb
	static void sapxepTangTheoDTB(sinh_vien[] arr) {
	    for(int i = 0; i < soluong - 1; i++) {
	        for(int j = i + 1; j < soluong; j++) {
	            if(arr[i].diemTB > arr[j].diemTB) {
	                sinh_vien temp = arr[i];
	                arr[i] = arr[j];
	                arr[j] = temp;
	            }
	        }
	    }
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		sinh_vien []sv= new sinh_vien[10];
		for(int i=0;i<3;i++)
		{
			System.out.println("Nhap sinh vien thu "+(i+1)+":");
			sv[i]= new sinh_vien();
			sv[i].nhapTT();
			System.out.println("---------------");
		}
//		for(int i=0;i<3;i++)
//		{
//			System.out.println("Sinh vien thu "+(i+1)+":");
//			System.out.println("_______________");
//			sv[i].inTT();
//			System.out.println("---------------");
//	
//		}
		
		//tim kiem theo ten
		System.out.println("TIM KIEM SINH VIEN TEN 'Lan' : ");
		sinh_vien tkt[]= timkiem("Lan", sv);
		for(int i=0; i<tkt.length;i++)
		{
			if(tkt[i] != null) tkt[i].inTT();
		}
		System.out.println("=================");
//		
		//tim sinh viên có dtb cao hơn hoặc bằng dtb
//		System.out.println("SINH VIEN CO DTB >= 8.4");
//		sinh_vien tkd[] = timkiem1(8.4, sv);
//		for(int i=0 ;i<tkd.length;i++)
//		{
//			if(tkd[i] != null) tkd[i].inTT();
//		}
//		System.out.println("=================");
//		
		//tim sinh vien co dtb thap hon dtb
//		System.out.println("SINH VIEN CO DTB < 4.0");
//		sinh_vien tk[] = timkiem2(4.0, sv);
//		for(int i=0 ;i<tk.length;i++)
//		{
//			if(tk[i] != null) tk[i].inTT();
//		}
//		System.out.println("=================");
		
		// Goi ham sap xep 
		sapxepTangTheoDTB(sv);
		System.out.println("DANH SACH SINH VIEN DA SAP XEP:");
		System.out.println("==================");
		for(int i=0;i<3;i++)
		{
			sv[i].inTT();
			System.out.println("-------------");
		}
	}

}
