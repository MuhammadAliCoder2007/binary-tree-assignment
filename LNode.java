class LNode{
 private int val;
 private LNode next;
 
 public LNode(int v, LNode n){
  val = v;
  next = n;
 }
 
 public int getVal(){return val;}
 public LNode getNext(){return next;}
 public void setVal(int v){val = v;}
 public void setNext(LNode n){next = n;}
 
}