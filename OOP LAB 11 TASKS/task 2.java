class A{
    String name ="Omama Tanveer";
    void abc(){
        System.out.println("Omama");
    }
}
class B{
    A a= new A();
   void display(){
       System.out.println(a.name);
   }

}
public class Task02{
    public static void main(String[] args) {
//        abc();
        A a1 = new A();
        B b = new B();
//        b.display();
//        b.a = a1;
        b.display();
    }
}