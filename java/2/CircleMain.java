public class CircleMain {
	public static void main(String[] args) {
		Circle c = new Circle(0, 0, 2);
		c.enlarge(2);
		System.out.println("r: " + c.r);

		System.out.println(c.getArea());
	}
}
