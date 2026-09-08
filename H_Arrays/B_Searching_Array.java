public class B_Searching_Array{
 public static void main(String[] args){
     int[] scores ={50,60,70,80,65};
     int target =80;
     boolean found = false;

     for(int i=0;i<scores.length;i++){
        if (scores[i] ==target){
            found = true;
            break;
        }
     }
       if(found){
        System.out.println("Score found");
       }else{
        System.out.println("Score not found");
       }
 }
}