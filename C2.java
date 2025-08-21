import java.util.*;
import java.io.*;
//Muhammad Ali
// checks for spelling
public class C2 {
  public static void main(String[]args) {
   HashSet<String> dictionary = new HashSet<>(); ///geneateing hashset
   String fname = "dictionary.txt";
   try {
     Scanner inf = new Scanner(new File(fname));
     while(inf.hasNext()) {
     dictionary.add(inf.next().toLowerCase()); //covernst everything to lowercase
     }
        inf.close();
   }

   catch (IOException e) {
      System.out.println(e);
      return;
   }
   // goes through the
   for (String word : args) {
      String w = word.toLowerCase();
      //if the word is contained in the list, its is spelled right
        if (dictionary.contains(w)) {
            System.out.println(word + " word is spelled right");
        } else {
            System.out.println(word+" word is spelled WRONG");
            }
        }
    
    
  }
}