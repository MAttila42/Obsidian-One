package plane;

public class PublicCircle {
	private double x;
	private double y;
	private double radius;

	public void setX(double value) {
		this.x = value;
	}
	
	public void setY(double value) {
		this.y = value;
	}

	public void setRadius(double value) {
		this.radius = value;
	}

	public PublicCircle() {
		this.x = 0;
		this.y = 0;
		this.radius = 1;
	}

	public double getArea() {
		return this.radius * this.radius * Math.PI;
	}
}
