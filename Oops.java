class Pen
{
 String color;
 String type;
 int a;
public void write()
{
System.out.println("Writing something");
}
public int write(int a)
{ 
System.out.println("Writing something" +a);
return a;
}
public void scolor()
{
 System.out.println(this.color);
}
}

public class Oops
{
 public static void main(String args[])
 {
  Pen pen1 = new Pen();
  Pen pen2 = new Pen();
  pen1.write();
  pen1.color = "yellow";
  pen1.type = "ball";
  
  pen2.color = "black";
  pen2.type = "Ball point";
  pen1.scolor();
  pen1.write(1);
  pen2.write(3);
  pen2.scolor();      
   
}
}