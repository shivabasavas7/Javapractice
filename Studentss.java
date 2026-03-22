class Studentss
{
 String name;
 int age;
 int sem;
 String branch;
 
 void setdata(String sname , int sage , int sem , String branch);
 {
  name = sname;
  age = sage;
  this.sem = sem;
  this.branch = branch;
 }
 

 void display();
 {	System.out.println("Students Name = " + name);
 	System.out.println("Students Name = " + age);
 	System.out.println("Students Name = " + sem);
 	System.out.println("Students Name = " + branch);
 }
  public static void main(String args[])
{ studentss s1 = new Studentss ("Shivabasava",18,4,"cs");
  s1.display();
}
} 
