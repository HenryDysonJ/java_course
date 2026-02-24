class Human {
  private String name = "Henry";
  private int age = 11;
  
  public int getAge(){
    return age;
  }
  public void setAge(int n){
     age = n ;
  }

  public String getName(){
    return name;
  }

   public void setName( String n){
     name = n;
  }
}


public class Encapsulations {

    public static void main(String a[]){

        Human info = new Human();
        info.setAge(23);
        info.setName("Henry");

        System.err.println(info.getName()+" " + info.getAge());

        // Getters and Setters

    }
}