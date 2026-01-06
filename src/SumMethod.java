class calc{
   static int add(int a, int b){
    return a+b;
}
}
public class Main {
    public static void main(String[] args) {
        int a = 10;
        int b = 5;

        System.out.println(calc.add(a,b)); 
    }
   
}