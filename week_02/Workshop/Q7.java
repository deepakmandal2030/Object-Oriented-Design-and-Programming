
package Workshop;

abstract class AbstractShape {
    abstract double area();
}

class AbstractCircle extends AbstractShape {
    double radius = 5;

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

class AbstractRectangle extends AbstractShape {
    double length = 10;
    double width = 5;

    @Override
    double area() {
        return length * width;
    }
}
