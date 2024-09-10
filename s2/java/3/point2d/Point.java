package point2d;

public class Point {
	private double x;
	private double y;

	public double getX() {
		return this.x;
	}

	public void setX(double value) {
		this.x = value;
	}

	public double getY() {
		return this.y;
	}

	public void setY(double value) {
		this.y = value;
	}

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
