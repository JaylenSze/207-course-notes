/**
 * A rectangle with a width and a height.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructs a rectangle with the given width and height.
   *
   * @param width the width of the rectangle
   * @param height the height of the rectangle
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Returns the area of the rectangle.
   *
   * @return the area of the rectangle
   */
  public double area() {
    return this.width * this.height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor the factor to scale the height and width by
   */
  public void scale(double factor) {
    this.width *= factor;
    this.height *= factor;
  }

  /**
   * Returns whether this rectangle is larger than the other rectangle.
   *
   * @param other another rectangle
   * @return whether this rectangle is larger than the other rectangle
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
