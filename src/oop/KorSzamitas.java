
package oop;


public class KorSzamitas {

 
    public static void main(String[] args) {


        //példányosítás
        Kor kor1= new Kor();
        kor1.setR(0);
        Kor kor2= new Kor();
        kor2.setR(5);
        Kor kor3 = new Kor();
        kor3.setR(6);

    double t1= kor1.getKerulet();
    double k1= kor1.getTerulet();
    double t2= kor2.getKerulet();
    double k2= kor2.getTerulet();
    double t3= kor3.getKerulet();
    double k3= kor3.getTerulet();

    System.out.println("Az 1. kör kerülete: " + t1);
    System.out.println("Az 2. kör kerülete: " + t2);
    System.out.println("Az 3. kör kerülete: " + t3);
    System.out.println("Az 1. kör területe: " + k1);
    System.out.println("Az 2. kör területe: " + k2);
    System.out.println("Az 3. kör területe: " + k3);

    }
    
}
