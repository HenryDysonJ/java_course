class Human {
  private int age; // intsance variable
  
  // ===> Constructor

  public Human (){ // default constructor
    System.err.println("This is Constructor");
    age = 20;
  }

  public Human (int a){ // parametrized constructor
     age = a;
  }

  public void setAge(int age){ // set methods
    this.age = age;
  }

  public int getAge(){
    return age;
  }
    
}

public class ThisKey {
    public static void main(String a[]){
     Human obj = new Human();

     obj.setAge(27);
     System.out.print(obj.getAge());
    }    
}

