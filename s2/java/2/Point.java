public class Point {
	public double x;
	public double y;

	public Point() {}

	public Point(double x, double y) {
		this.x = x;
		this.y = y;
	}

	public void move(double dx, double dy) {
		this.x += dx;
		this.y += dy;
	}

	public Point mirror(Point p) {
		this.y += 2 * (p.y - this.y);
		this.x += 2 * (p.x - this.x);

		return this;
	}

	public Point mirror(double cx, double cy) {
		this.x += 2 * (cx - this.x);
		this.y += 2 * (cy - this.y);

		return this;
	}

	public double distance(Point p) {
		double x = this.x - p.x;
		double y = this.y - p.y;
		return Math.sqrt(x * x + y * y);
	}
}
