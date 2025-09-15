package com.codegnan.methods;

public class GeomentryDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Geometry shape= new Geometry();
       shape.base=10;
       shape.height=6;
       shape.sidea=5;
       shape.sideb=6;
       shape.sidec=7;
       shape.radius=7;
       System.out.println("Instance methods");
       //with return with para
       double rectArea=shape.calculRec(12,5);
       System.out.println("Tri area"+rectArea);
       
       
      //static methods
       //withreturn withpara
       double circlearea=Geometry.calcirarea(7);
       //without return with para
       System.out.println("circlearea"+circlearea);
       Geometry.printcirclecircumference(7);
       
       //without return without para
       Geometry.printfixTrapezium();
       
       //withreturn without para
       double fixedTriArea=Geometry.getfixTriarea();
       System.out.println("Fixed Tri"+fixedTriArea);

}
}
