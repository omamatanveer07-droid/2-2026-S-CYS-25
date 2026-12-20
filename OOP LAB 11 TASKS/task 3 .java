//Abstract and interfaces
//abstract - restricted rule
abstract class N{
    String name;
    abstract void name();
    abstract void age();
}
abstract class A extends N{
    void name(){
        System.out.println("Omama");
    }
    void age(){
        System.out.println(25);
    }
}
class B extends N{
    void name(){
        System.out.println("Harram");
    }
    void age(){
        System.out.println(15);
    }
}
public class Task03 {
    public static void main(String[] args) {
        B n =new B();
    }}