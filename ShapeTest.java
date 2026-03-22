 class Shape
{ String color;

}
 
class Circle extends Shape
{ double res;
 
 public void area(double pi, int r)
{ 
 res = 3.142 * r * r;
 System.out.println("Area of the circle is " + res);
}

public void dis()
{
 System.out.println("The area of the circle is " + res);
}

}

class Triangle extends Shape
{ double res;
public void area(int l , int h)
{
 res = 0.5*l*h;
 System.out.println("the area of triangle is: " + res);
}

public void dis()
{
 System.out.println("The area of the Triangle");
}
}

class ShapeTest
{
 public static void main(String args[])
{ 
  Circle C = new Circle();
  C.color = "red";
  C.area(3.142, 7);

  Triangle T = new Triangle();
  T.color = "black";
  T.area(5, 19); 
}
}