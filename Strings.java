public class Strings {
    public static void main(String a[]){
        // String name = new String("Henry");
        String name = "Henry";
        System.err.println(name);

        // ===> String Mutable - Im Mutable
        String myName = "Dyson";
        myName = name + " "+ myName;
        System.err.println("My name is " + myName);

        // ===> String Buffer - thread safe & String Builder - not safe
        StringBuffer str = new StringBuffer("Henry");
         str.append("Dyson");
         str.insert(10, "J");
         str.setLength(40);
         
         System.err.println(str);
    }
}
