import point2d.Point;

public class PointMain {
	public static void main(String[] args) {
		Point p = new Point();
		System.out.println("x: " + p.getX() + "\ty: " + p.getY());

		Point p2 = new Point();
		p2.setX(5);
		p2.setY(7);
		System.out.println("x: " + p2.getX() + "\ty: " + p2.getY());
		
		Point p3 = new Point(3, 4);
		p3.move(1, 1);
		p3.move(2, 2);
		System.out.println("x: " + p3.getX() + "\ty: " + p3.getY());

		Point p4 = new Point(5, 6)
			.mirror(0, 0)
			.mirror(0, 0);
		System.out.println("x: " + p4.getX() + "\ty: " + p4.getY());

		Point p5 = new Point(5, 6)
			.mirror(p);
		System.out.println("x: " + p5.getX() + "\ty: " + p5.getY());

		System.out.println(p5.distance(p));
	}
}
