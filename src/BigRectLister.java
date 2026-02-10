import java.awt.Rectangle;
import java.util.ArrayList;

public class BigRectLister {
    public static void main(String[] args) {
        ArrayList<Rectangle> rects = new ArrayList<>();
        BigRectangleFilter filter = new BigRectangleFilter();

        rects.add(new Rectangle(1, 1));
        rects.add(new Rectangle(1, 2));
        rects.add(new Rectangle(2, 2));
        rects.add(new Rectangle(2, 3));
        rects.add(new Rectangle(3, 3));
        rects.add(new Rectangle(1, 5));
        rects.add(new Rectangle(5, 5));
        rects.add(new Rectangle(2, 10));
        rects.add(new Rectangle(1, 1));
        rects.add(new Rectangle(4, 4));

        System.out.println("Rectangles with Perimeter > 10:");
        for (Rectangle r : rects) {
            if (filter.accept(r)) {
                System.out.println("Rectangle [W=" + r.width + ", H=" + r.height + "] Perimeter: " + (2*(r.width + r.height)));
            }
        }
    }
}