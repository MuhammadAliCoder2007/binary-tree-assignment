
class BTree{
 private BNode root;
 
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
 
 public int depth(int v) {
   if (contains(v,root) == false) {
    return -1; 
   }
   return depth(v,root);
 }
 public int depth(int v, BNode branch) {
   if(v==branch.getVal()) {
    return 1; 
   }
   if (v<branch.getVal()) {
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
   if (v > branch.getVal()) {
     return contains(v, branch.getLeft()); 
   } else {
     return contains(v, branch.getRight());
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
 
 @Override
 public String toString(){
  String ans = stringify(root);
  if(ans != ""){
   ans = ans.substring(0, ans.length()-2);
  }
  return "[" + ans + "]";
 }
 
 public String stringify(BNode branch){
  if(branch == null){
   return "";
  }
  else{
   return stringify(branch.getLeft()) +
       branch.getVal() + ", " +
       stringify(branch.getRight());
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

