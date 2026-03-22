class Student
{
 String name;
 String branch;
 double age;
 int a, b;

public void info()
{
 System.out.println(name);
 System.out.println(age);
 System.out.println(branch);
}

Student()
{
 System.out.println("The msg from default constructor");
}

}
class StTest
{
 public static void main(String args[])
{
 Student s1 = new Student();
 s1.name = "Shivu";
 s1.branch = "CS";
 s1.age = 18;
 s1.info();
}
 
}