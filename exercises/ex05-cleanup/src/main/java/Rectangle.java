public class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width,double height){
        this.width = width;
        this.height = height;
    }

    /**
     * Returns the area of the rectangle
     * @return the area of the rectangle
     */
    public double area(){
        return this.width * this.height;
    }

    /**
     * scales the rectangle
     * @param factor: scales the height and width by factor
     */
    public void scale(double factor) {
      this.width *= factor;
      this.height *= factor;
    }

    /**
     * Returns whether this rectangle is larger than the other rectangle
     * @param other another rectangle
     * @return whether this rectangle is larger than the other rectangle
     */
    public boolean isLargerThan(Rectangle other){
        return area() > other.area();
    }
}
