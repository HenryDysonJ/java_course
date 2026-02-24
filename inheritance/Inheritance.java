package inheritance;

public class Inheritance {
   public static void main(String[] args) {

        AdvanceCalc obj = new AdvanceCalc();
        int res1 = obj.add(20, 10);
        int res2 = obj.sub(20, 10);
        int res3 = obj.multi(20, 10);
        int res4 = obj.divi(20, 10);

        System.out.println(res1 + " " + res2);
        System.out.println(res3 + " " + res4);
   }
}