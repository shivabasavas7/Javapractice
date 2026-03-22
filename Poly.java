class Studenta
{
 String name;
 String branch;
 double age;

Studenta()
{
 System.out.println("NO arguments passed");
}
//
Studenta(String name, String branch)
{
 this.name = name;
 this.branch = branch;
//
}
Studenta(String name, String branch, double age)
{
 this.name = name;
 this.branch = branch;
 this.age = age;
//
}

public void info()
{
 System.out.println(this.name);
 System.out.println(this.age);
 System.out.println(this.branch);
}

}

class Poly
{
 public static void main(String args[])
 {
  Studenta s1 = new Studenta();
  Studenta s2 = new Studenta("Shivu", "CS");
  Studenta s3 = new Studenta("Karan", "Arts", 17.0);
  s1.info();
  s2.info();
  s3.info();

 }
}