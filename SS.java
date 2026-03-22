class Studentt
{
 String name;
 String branch;
 double age;

Studentt()
{
 System.out.println("NO arguments passed");
}
Studentt(Studentt S2)
{
 this.name = S2.name;
 this.branch = S2.branch;
 this.age = S2.age;
}
public void info()
{
 System.out.println(this.name);
 System.out.println(this.age);
 System.out.println(this.branch);
}

}

class SS
{
 public static void main(String args[])
 {
  Studentt S1 = new Studentt();
  S1.name = "Shivu";
  S1.branch = "CS";
   S1.age = 18.0;

Studentt S2 = new Studentt(S1);
S2.info();


  
 }
}
