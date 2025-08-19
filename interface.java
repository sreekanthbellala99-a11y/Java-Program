public class interfaces {
	public interface
	{
		double getArea();
	}
	public abstract class Rectangle implements Shape
	{
		private double width,height;
		public Rectangle(double width,double height)
		{
			this.width=width;
			this.height=height;
		}
		
		public double getArea()
		{
			return width*height;
		}
	}
	public class Circle implements Shape
	{
		private double radius;
		public Circle(double radius)
		{
			this.radius=radius;
		}
		public double getArea()
		{
			return Math.PI*radius*radius;
		}
	}
	public static final Shape rect = null;
	{
    	public class Rectangle1
    	{
	      	public static void main(String args[])
		    {
		    	Shape rect1=new Rectangle1(5,8);
			    Shape circ=new Circle(4);
			    System.out.println("Rectangle1Area:"+rect1.getArea());
			    System.out.println("CircleArea:"+circ.getArea());
		    }
	    }
	}
}
