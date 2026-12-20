package ShopModel;

public class RectangleMain {
public static void main(String[] args) {
	Rectangle r1=new Rectangle();
	System.out.printf("new Rectangle()-> %.1f x %.1f%n", r1.getWidth(), r1.getHeight());
	Rectangle r2=new Rectangle(3);
	System.out.printf("new Rectangle(3) -> %.1f x %.1f%s%n",r2.getWidth(),r2.getHeight(), r2.isSquare() ? ",квадрат" : "");
	r2.scale(2, 0.5);
	System.out.printf("scale(2, 0.5) -> %.1f x %.1f%n", r2.getWidth(), r2.getHeight());
	System.out.printf("Талбай: %.1f%n", r2.getArea());
}
}