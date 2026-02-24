class Student {     // ✅ OUTSIDE main()
    String names;
    int id;
}


public class array {

    public static void main(String a[]) {

        // array syntex
        int nums[] = new int[4];

        // creation of values
        int arrNum[] = { 1, 2, 3, 4, 5 };
        arrNum[0] = 10;

        int arrNum1[] = new int[10];
        // System.out.println(arrNum1);

        // multi dimension array
        int multiArray[][] = new int[3][4];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                // System.out.print(multiArray[i][j] + " ");
            }
            // System.out.println();
        }

        // jagged Array
        int  numJagged[][] = new int[3][];

            numJagged[0] = new int[3];
            numJagged[1] = new int[4];
            numJagged[2] = new int[2];

            for(int i=0; i<numJagged.length; i++){
               for(int j=0; j<numJagged[i].length; j++){
                numJagged[i][j] = (int)(Math.random()*10);
               }
            }

            for(int n[]:numJagged){
                for(int m:n){
                    System.out.print(m+" ");
                }
                System.out.println();
            }

            // Array Drawbacks

            // Array of Objects to store

            Student s1 = new Student();
            s1.names ="Henry";
            s1.id   =1;

            Student s2 = new Student();
            s2.names ="Dyson";
            s2.id   =2;

            Student s3 = new Student();
            s3.names ="Black";
            s3.id   =3;

            Student students[] = new Student[3];
            students[0] = s1;
            students[1] = s2;
            students[2] = s3;
            
            for(int i=0; i<students.length; i++){
                System.out.println(students[i].names+": "+students[i].id);
            }

            // Enhanced For loops
            System.out.println();
            for(Student stud:students){
                System.out.println(stud.names+": "+ stud.id);
            }
    }
}
