import java.awt.Rectangle;
import java.util.ArrayList;

public class BigRectLister {
    public static void main(String[] args) {
        ArrayList<Rectangle> rects = new ArrayList<>();

        // Add 10 rectangles (some small, some big)
        rects.add(new Rectangle(1, 1));
        rects.add(new Rectangle(2, 2));
        rects.add(new Rectangle(3, 2));
        rects.add(new Rectangle(5, 1));
        rects.add(new Rectangle(4, 2));
        rects.add(new Rectangle(1, 5));
        rects.add(new Rectangle(6, 2));
        rects.add(new Rectangle(10, 1));
        rects.add(new Rectangle(3, 5));
        rects.add(new Rectangle(7, 4));

        BigRectangleFilter filter = new BigRectangleFilter();

        System.out.println("Rectangles with perimeter > 10:");
        for (Rectangle r : rects) {
            if (filter.accept(r)) {
                System.out.println(r + " perimeter=" + (2 * (r.width + r.height)));
            }
        }
    }
}
