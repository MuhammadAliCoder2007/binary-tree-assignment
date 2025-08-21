//Mihammad Ali

class BTest{
  
  public static void main(String []args){
    
    BTree oak = new BTree();
    
    oak.add(30);
    oak.add(20);
    oak.add(40);

    
    System.out.println(oak);
    System.out.println(oak.depth(50));
    System.out.println(oak.display(3));
    System.out.println(oak.countLeaves());
    System.out.println(oak.height());
    System.out.println(oak.isAncestor(50,3));
    
    System.out.println( oak.isBalanced());
  }
}

class BTree{
  private BNode root;
  public static final int IN =1,PRE=2, POST =3; //initialzaing numbers for striingify
  
  public BTree(){
    root = null;
  }
  
  public void add(int v){
    if(root == null){
      root = new BNode(v);
    }
    else{  
      add(v, root);
    }
  }
  public void add(int v, BNode branch){
    if(v < branch.getVal()){
      if(branch.getLeft() == null){
        branch.setLeft(new BNode(v));
      }
      else{
        add(v, branch.getLeft());
      }
    } 
    else if(v > branch.getVal()){
      if(branch.getRight() == null){
        branch.setRight(new BNode(v));
      }
      else{
        add(v, branch.getRight());
      }
    }
  }
  public void add(BTree tree) {
    addTree(tree.root);  
}
  public void addTree(BNode tmp) {
    if (tmp != null) { //if the root deosnt equal null, then it goes through alll the vlaues and adds it to the tree 
        add(tmp.getVal()); 
        addTree(tmp.getLeft());
        addTree(tmp.getRight()); 
    }
}

  
//// Delete doesnt work, thats why its commented out
//public void graft(BNode v){
//  if (v==null) {
//   return ;
//  }
//    if(root == null){
//      root = v;
//    }
//    else{  
//      graft(v, root);
//    }
//  }
//  public void graft(BNode v, BNode branch){
//    if(v.getVal() < branch.getVal()){
//      if(branch.getLeft() == null){
//        branch.setLeft(v);
//      }
//      else{
//        graft(v, branch.getLeft());
//      }
//    } 
//    else if(v.getVal() > branch.getVal()){
//      if(branch.getRight() == null){
//        branch.setRight(v);
//      }
//      else{
//        graft(v, branch.getRight());
//      }
//    }
//  }
//}
//  public int delete(int v, BNode branch) {
//    if (branch ==null) {
//     return ; 
//    }
//    if (v<branch.getVal()) {
//      branch.getLeft().getVal() = v;
//    } else if (v>branch.getVal()){
//      branch.getRight().getVal() = v;
//    } 
//    }
  
//  BNode findParent(int v) {
//    return findParent(v, root, null); 
//}
//
//BNode findParent(int v, BNode current, BNode parent) {
//    if (current == null) {
//        return null; 
//    }
//    if (current.getVal() == v) {
//        return parent;
//    }
//    if (v < current.getVal()) {
//        return findParent(v, current.getLeft(), current);
//    } else {
//        return findParent(v, current.getRight(), current);
//    }
//}

  

  
  public boolean isBalanced() {
    BNode tmp = root;
    return isBalanced(tmp) != -1; //-1 is an indicator that its isnt baalcned
  }
  public int isBalanced(BNode branch)  {
      if (branch == null) { //checking for null
        return 0;
        }
        
        int r = isBalanced(branch.getRight());   //goes through right and left of the nodes
        int l = isBalanced(branch.getLeft()); 

        if (Math.abs(l-r) > 1) {  //if the value is greater than 1, its imbalnced
            return -1;
        }
        return Math.max (l, r) + 1; //return the balanced height
  }
                                        
                                        

  
  BNode find(int v) {
    return find(v,root); 
  }
  BNode find(int v, BNode branch) {
    if( branch ==null || branch.getVal() ==v) {
      return branch; 
    }
    if(v < branch.getVal()) {
      return find(v,branch.getLeft()); 
    } else {
      return find(v, branch.getRight()); 
    }
    
  }
  
  //finds the depth where integere is found
  public int depth(int v) {
    if (contains(v,root) == false) {
      return -1; 
    }
    return depth(v,root);
  }
  
  public String display(int mode) {
    String ans = "";
    //runs it based on which one is called
    if(mode == IN){
      ans = stringify(root);
    } else if (mode ==PRE) {
      ans = stringifyPre(root);
    } else if (mode ==POST) {
      ans = stringifyPost(root);
    }
    return ans;
  }
  public int depth(int v, BNode branch) {
    if(v==branch.getVal()) { //if its the first val, reutrns 1
      return 1; 
    }
    if (v<branch.getVal()) { //as it goes down the left nodes adds it keeps track of it
      return depth(v,branch.getLeft()) +1; 
    } else{
      return depth(v,branch.getRight()) +1;
    }
    
  }
  public boolean contains(int v, BNode branch) {
    if(branch == null) {
      return false; 
    }
    if (branch.getVal() == v) {
      return true; 
    }
    if (v < branch.getVal()) {
      return contains(v, branch.getLeft()); 
    } else {
      return contains(v, branch.getRight());
    }
    
  }
  

  //returns the number of leaves
  public int countLeaves() {
    return countLeaves(root);
  }
  public int countLeaves(BNode branch) {
    if (branch ==null) { //if the first val is null reutrn zero
      return 0;
    } 
    if (branch.getRight() == null && branch.getLeft() == null) { /// if the right and ledt of first one is null retirn 1
      return 1;
    } else  {
      return  countLeaves(branch.getLeft()) + countLeaves(branch.getRight()) ; // goes thorugh left and right and adds it roghrtehr
    }
    
  }

  public int height() {
     return height(root);
  }
  
  public int height(BNode branch) {
    if (branch == null) {
      return 0;
    }
    //goes theough bothleft and right and prints out hte max one
    int h1 = height(branch.getLeft());
    int h2 = height(branch.getRight());
    return Math.max(h1, h2) + 1;
  }
  public boolean isAncestor(int ancestor, int child) {
    //check if the ancestor of the child
    BNode ancNode = find(ancestor);
    BNode desNode = find(child,ancNode); //finds ancestor and then root of it
    if(desNode == null || desNode == ancNode){
      return false;
    }
    else {
      return true;
    }
  }
  
  
  public void display() {
    //displayes all the string
    System.out.println(toString());
    
  }

  @Override

  public String toString(){
    String ans = stringify(root);
    if(ans != ""){
      ans = ans.substring(0, ans.length()-2);
    }
    return "[" + ans + "]";
  }
  //in method
  public String stringify(BNode branch){
    if(branch == null){
      return "";
    }
    else{
      return stringify(branch.getLeft()) + //fo
        branch.getVal() + ", " +
        stringify(branch.getRight());
    }
  }
  public String stringifyPre(BNode branch) { //pre method
    if (branch == null) {
      return ""; 
    } else {
      return branch.getVal()+", " //frirrst val, left and then right
        + stringifyPre(branch.getLeft()) +
        stringifyPre(branch.getRight());
    }
    
  }
  public String stringifyPost(BNode branch) {
    if (branch == null) {
      return ""; 
    } else {
      return stringifyPost(branch.getLeft()) + //left , right and then the first val
        stringifyPost(branch.getRight()) + branch.getVal() + ",";
    }
    
  }
  
}

class BNode{
  private int val;
  private BNode left, right;
  
  public BNode(int v){
    val = v;
    left = null;
    right = null;
  }
  
  public int getVal(){
    return val;  
  }
  public BNode getLeft(){
    return left;
  }
  public BNode getRight(){
    return right;
  }
  public void setLeft(BNode bn){
    left = bn;
  }
  public void setRight(BNode bn){
    right = bn;
  }
}