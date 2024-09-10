package plane.but.not.flying;

import plane.PublicCircle;

public class CircleMain {
	public static void main(String[] args) {
		PublicCircle c = new PublicCircle();
		System.out.println(c.getArea());
		c.setX(5);
		c.setY(2);
		c.setRadius(10);
		System.out.println(c.getArea());
	}
}
