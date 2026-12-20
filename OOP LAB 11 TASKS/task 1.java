/Inheritence
class A{
    String name = "Omama";
    int roll_num =25;
    String cNIC = "3320506-244-184";
}
class B extends A{
    void display(){
        System.out.println("Name : "+name);
        System.out.println("Roll Number : "+roll_num);
        System.out.println("C NIC : "+cNIC);
    }
}

public class Task01{
    public static void main(String[]args){
        B b1 = new B();
        b1.display();
    }
}