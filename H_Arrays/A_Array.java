// An array allows us to store multiple values of the same datatypes in one variable
public class A_Array {
    public static void main(String[] args) {
        int[] numbers ={21,212,323,434,215,642,756,568,789,810}; // Declare and initialize an array of integers
     // Array indexing starts from 0, so the first element is at index 0, the second at index 1, and so on.
        System.out.println(numbers[0]); // Accessing the first element of the array
        System.out.println(numbers[1]); 
        System.out.println(numbers[2]);
        System.out.println(numbers[3]); 
        System.out.println(numbers[4]); 
        System.out.println(numbers[5]);  
        System.out.println(numbers[6]); 
        System.out.println(numbers[7]); 
        System.out.println(numbers[8]); 
     // Changing an Array value
     numbers[2] =1000;
     System.out.println(numbers[2]);
     // Array Length
     System.out.println(numbers.length);
     // Creating an Array
      int[] scores= new int [3];
      scores[0]=21;
      scores[1]=41;
      scores[2]=31;
      scores[3]=11;
     // Looping through an Array
     //for(int i=0;i<scores.length;i++){
     // System.out.println(scores[i]);
      // Finding the total
      int total=0;
      for(int i=0;i<numbers.length;i++){
         total+=numbers[i];
      }
      System.out.print("Total:"+total);
     }
   /*Please note that arrays can store different types depending on the arrays declared type
   int[] numbers;
   double[] prices;
   String[] names;
   Char[] letters;
   boolean[] answers;*/


   }
