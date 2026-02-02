package variable1;

public class Main1 {
    int no = 100;               //instance variable

    void m1(){
        int no1 = 10;           //local variable
        System.out.println(no + no1);
    }
    void m2(){
        int no2 = 20;
        System.out.println(no + no2);
    }
    public static void main(String[] args) {
        Main1 m1 = new Main1();
        m1.m1();
        m1.m2();

    }
}
