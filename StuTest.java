class Studentss
{
 String name;
 double age;
 int sem;
 String branch;

 Studentss (String sname , double sage , int sem , String branch)
 {
  name = sname;
  age = sage;
  this.sem = sem;
  this.branch = branch;
 }
 

 void displaydata()
 {	System.out.println("Students Name = " + name);
 	System.out.println("Students Name = " + age);
 	System.out.println("Students Name = " + sem);
 	System.out.println("Students Name = " + branch);
 }

}

  class StuTest
{
  public static void main(String args[])
{ Studentss s1 = new Studentss("Shivabasava", 18, 4, "CS"); 
  s1.displaydata();
}
}
 
