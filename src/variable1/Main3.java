package variable1;

    public class Main3 {
        String name = "java";     //instance variable
        int rolln = 202;

        void display(){
            int year = 2026;     //local variable

            System.out.println("Name: "+name);
            System.out.println("Rollno: "+rolln);
            System.out.println("Year: "+year);
        }
        public static void main(String[] args) {
            Main3 obj = new Main3();
            obj.display();

        }
    }

