 import java.util.*;
 class CE2
 {
    public static void main(String args[]) {
        LinkedList<Integer> lis=new LinkedList<Integer>();
        lis.add(10);
        lis.add(20);
        lis.add(30);
        lis.add(40);
        lis.add(2,8);

        //System.out.println(lis);
        //System.out.println(lis.size());
        //System.out.println(lis.contains(40));

        //iterate by using for each loop
         /*for(Integer ele:lis) {
            System.out.println(ele);
        } */
        
        //iterate by using for loop
        /*for(int i=0;i<lis.size();i++) {
        System.out.println(lis.get(i));
       } */

       //printing in reverse order 
       for(int i=lis.size()-1;i>=0;i--) {
        System.out.println(lis.get(i));
       }
    }
 }