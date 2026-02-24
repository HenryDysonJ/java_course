class Mobile {
    // static variable
    String brand;
    int price;
    static String name;

    public void show() {
        System.out.println(brand + ":" + price + ":" + name);
    }
    
    // static methods
    public static  void showMobile(Mobile obj){
        System.out.println(obj.brand + ":" + obj.price + ":" + obj.name);
        System.out.println("This is Static methods");
    }
    
    // static blocks
    static {
        name = "Moto";
        System.out.println("This is Static Blocks");
    }
}

public class StaticVariable {
    public static void main(String a[]) throws ClassNotFoundException {

        // Static variables
        Mobile obj1 = new Mobile();
        obj1.brand = "Apple";
        obj1.price = 12000;
        Mobile.name = "A1";

        Mobile obj2 = new Mobile();
        obj2.brand = "MI";
        obj2.price = 12000;
        Mobile.name = "Note 7";

        Mobile.name = "Note 6 pro";

        obj1.show();
        obj2.show();
        Mobile.showMobile(obj1);

        Class.forName("Mobile");
    }
}
