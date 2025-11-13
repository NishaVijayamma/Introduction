package intro;
/*
Skapa ett program som beräknar funktionen ax3 + 7 och skriver ut resultatet. Variablerna
a och x ska läsas in.
 */

public class Assignment6 {
// function with parameters a,x and return the value of ax3+7 when the function is called
        static int myMethod(int a, int x) {
            return a*x*3 + 7;
        }
    public static void main(String[] args) {
          int result =  myMethod(2,3);  // myMethod is the function name  having arguments 2 and 3
        System.out.println(result);

    }
}
