package com.codegnan.methods;
public class Geometry {
    //instance variable 
	   double base,height;
	   double sidea,sideb,sidec;
	   double radius;
	   static final double PI=3.14159;//static var
	   
	   //-------instance method in all 4 position combination---
	   
	   //with return with para
	   public double calculRec(double length,double breath) {
		   return length*breath;
	   }
	   
	   
	   //without return with para
	   
	   public void printtriperi(double a,double b,double c) {
		   double perimeter=a+b+c;
		   System.out.println("tri perimeter"+perimeter);
	   }
	   
	   
	   //without retun with out para 
	   
	   
	   public void displayData() {
		   System.out.println("stored dims");
		   System.out.println("base"+base+"height"+height);
		   System.out.println("sides"+sidea+","+sideb+","+sidec);
		   System.out.println("radius"+radius);
	   }
	   
	   //with return without para
	   public double storedTriArea() {
		    return 0.5*base*height;
	   }
	   
	   
	   //static methods
	   //withreturn with parameters cal ciecle area 
	   public static double calcirarea(double radius) {
		   return PI*radius*radius;
		 
	   }
	   //without return withpara print circle circumference
	   public static void printcirclecircumference(double radius) {
	   double circumference=2*PI*radius;
	   System.out.println("cicle circumference"+circumference);
	   }
	   //without return without para
	   public static void printfixTrapezium() {
		   double a=8,b=6,h=4;
		 //  double area=
	   }
	   
	   
	   //with return without para
	   public static double getfixTriarea() {
		   double base=5,height=3;
		   return 0.5*base*height;
	   }
	   
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		

	}

}