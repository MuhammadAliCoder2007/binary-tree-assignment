import java.util.*;
import java.io.*;

//Muhammad Ali
/// this program takes the list of picks and generate a file that has each movie and a list of students that will be watching the movie. The list of students must be sorted by last name
// took help from my dad with some spects of the code

public class C3 {
  public static void main(String[]args) {
    String fname = "picks.txt";
    HashMap<String, List<String>> movieList = new HashMap<String, List<String>>();
    try {
      Scanner inf = new Scanner(new File(fname));
       while(inf.hasNextLine()) {
       String line = inf.nextLine();
       
       //arranges the student names and movies
       
       String [] parts = line.split(",");
       String movie = parts[2];
       String student = parts[1] + ", " +  parts[0];
       
       movieList.putIfAbsent(movie, new ArrayList<>()); //adds the movie if not already added
       movieList.get(movie).add(student);
      }
       
      
       
       List<String> movies = new ArrayList<>(movieList.keySet());
        Collections.sort(movies);

      FileWriter myWriter = new FileWriter("movieoutput.txt"); //got it onli e

        // Output
        for (String movie : movies) { //goes through all the movies
            myWriter.write(movie +"\n"); //prints movies
            List<String> students = movieList.get(movie);
            Collections.sort(students); // sort by last name
            for (String name : students) {
              //adds name after movies
                myWriter.write("  " + name + "\n"); 
                
            }

        }
        
      myWriter.close();
    }
   catch (IOException e) {
      System.out.println(e);
      return;
   }
   
    
  }
}