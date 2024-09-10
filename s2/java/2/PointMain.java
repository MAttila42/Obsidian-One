public class PointMain {
	public static void main(String[] args) {
		Point p = new Point();
		System.out.println("x: " + p.x + "\ty: " + p.y);

		Point p2 = new Point();
		p2.x = 5;
		p2.y = 7;
		System.out.println("x: " + p2.x + "\ty: " + p2.y);
		
		Point p3 = new Point(3, 4);
		p3.move(1, 1);
		p3.move(2, 2);
		System.out.println("x: " + p3.x + "\ty: " + p3.y);

		Point p4 = new Point(5, 6)
			.mirror(0, 0)
			.mirror(0, 0);
		System.out.println("x: " + p4.x + "\ty: " + p4.y);

		Point p5 = new Point(5, 6)
			.mirror(p);
		System.out.println("x: " + p5.x + "\ty: " + p5.y);

		System.out.println(p5.distance(p));
	}
}
