///Muhammad Ali
//program that takes a filename as an argument and displays a list of all of the w
//ords used in the file and the percentage of the file that each word represents.
//This list must be sorted in descending percentages.
import java.util.*;
import java.io.*;
public class Main {
  public static void main(String[]args) {
    String fname = "story.txt";
    HashMap<String, Integer>freq = new HashMap<String, Integer>();
    int total = 0;
    try {
      
      Scanner inf = new Scanner(new File(fname));
      
      while(inf.hasNext()) { // goes through the word, and keeps track of it
       String word = inf.next();
       total++;
       if(freq.containsKey(word)) {
        freq.put(word, freq.get(word) +1);
       } else {
        freq.put(word,1); 
        
       }
      }
      inf.close();
    }
    catch(IOException ex) {
      System.out.println(ex);
      return ;
    }
    List<Item> list = new ArrayList<>(); //creates the array list
    //took online help for this part
    for(String word: freq.keySet()) {
     double p =  ((double)freq.get(word)/ total) *100 ;
     list.add(new Item(word,p)); //adds the word to the list with the percentage
    }
    Collections.sort(list);
    //prints the word with the percdentage
    for (Item item :list) {
      System.out.printf("%s: %.2f\n", item.word, item.p);

    }
  }
  
  
}


class Item implements Comparable<Item> {
  String word;
  double p;
  
  public Item(String w, double pp) {
    word =w;
   p=pp;
  }
   @Override
  public int compareTo(Item other) {
    return Double.compare(other.p, this.p);
  }
  
  
}