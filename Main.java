class Add{
    int a;
    int b;
    int c;
    int d;
    Add(int a, int b){
        this.a = a;
        this.b = b;
        System.out.println("Sum of two numbers: " + (a + b));
    }
    Add(int a, int b, int c){
        this.a = a;
        this.b = b;
        this.c = c;
        System.out.println("Sum of three numbers: " + (a + b + c));
    }
    Add(int a, int b, int c, int d){
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        System.out.println("Sum of four numbers: " + (a + b + c + d));
    }
}

public class Main{
    public static void main (String[] args){
        Add obj1 = new Add(10000000, 5857);
        Add obj2 = new Add(10000000, 5857, 3000);
        Add obj3 = new Add(10000000, 5857, 3000, 450);
    } 
}

