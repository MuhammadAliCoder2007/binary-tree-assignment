import java.util.*;

public class JCF {
  public static void main(String[]args) {
    TreeSet<Person>group = new TreeSet<>();
    
    group.add(new Person("Cody", 100));
    group.add(new Person("Yasmin", 101));
    group.add(new Person("Tasnim", 102));
  }
}
  class Person implements Comparable<Person> {
    String name;
    int mark;
 
 public Person(String n, int m) {
  name = n;
  mark =m;
 }
 public int compareTo(Person p2) {
   if( mark == p2.mark) {
     return name.compareTo(p2.name);
   } else {
     return mark - p2.mark;
   }
 }
 @Override
 public String toString() {
  return name + " " + name; 
 }
}