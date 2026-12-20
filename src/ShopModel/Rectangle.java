package ShopModel;

public class Rectangle {
private double width;
private double height;
public Rectangle() {
	this(1.0, 1.0);
}
public Rectangle(double side) {
	this(side, side);
}
public Rectangle(double width, double height) {
	this.width=width;
	this.height=height;
}
public void scale(double k) {
	scale(k, k);
}
public void scale(double kw, double kh) {
	this.width *= kw;
	this.height *= kh;
}
public double getArea() {
	return width * height;
}
public boolean isSquare() {
	return Double.compare(width, height) == 0;
}
public double getWidth() {
	return width;
}
public double getHeight() {
	return height;
}
}
