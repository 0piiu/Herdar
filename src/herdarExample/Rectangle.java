package herdarExample;

public class Rectangle extends Shape{

	 double height;
	 double width;
	
	@Override
	public double area(double height, double width) {
		return height * width;
	}
}
