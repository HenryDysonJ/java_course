
// single methods
class Calculator {
    int a; // variable

    public int add(int x, int y) { // methods
        int result = x + y;
        return result;
    }
}

// multiple methods
class Computer {
    public String playMusic() {
        return "Music was playing...";
    }

    public String getMePen(int num) {
        if (num > 10) {
            return "Pen";
        }
        return "No Pen";
    }
}

// method overloading

class MethodOverload{
   public int addNums (int n1, int n2, int n3){
    int result = n1 + n2 + n3;
    return result;
   }

   public int addNums (int n1, int n2){
    int result = n1 + n2;
    return result;
   }

   public int addNums (int n1){
    int result = n1;
    return result;
   }
}

// ====> methods
public class ObjectMethod {
    public static void main(String a[]) {

        // single methods
        int num1 = 10;
        int num2 = 40;
        
        Calculator calc = new Calculator();
        
        int add = calc.add(num1, num2);
        System.out.println("Add num is :" + add);

        // multiple methods
        Computer comp = new Computer();

        String play = comp.playMusic();
        String result = comp.getMePen(11);

        System.out.println(play);
        System.out.println(result);

        // methods Overloading
        MethodOverload meth = new MethodOverload();
        int overResult = meth.addNums(10,20,30);
        int overResult2 = meth.addNums(10,20);
        int overResult3 = meth.addNums(10);
        System.out.println(overResult); 
        System.out.println(overResult2); 
        System.out.println(overResult3); 
        
        
    }
}
