package variable1;

public class Main2 {
    int a;                           //instance values default(0)

    void print(){
        int b = 50;
        System.out.println( a + b);  //local variables
    }
    void print2(){
        int c = 100;
        System.out.println( a + c);
    }
    public static void main(String[] args) {
        Main2 obj = new Main2();
        obj.print();
        obj.print2();
    }
}