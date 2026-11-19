package android.filterfw.geometry;

/* JADX INFO: loaded from: classes.dex */
public class Rectangle extends Quad {
    public Rectangle() {
    }

    public static Rectangle fromCenterVerticalAxis(Point point, Point point2, Point point3) {
        Point pointScaledTo = point2.scaledTo(point3.f133y / 2.0f);
        Point pointScaledTo2 = point2.rotated90(1).scaledTo(point3.f132x / 2.0f);
        return new Rectangle(point.minus(pointScaledTo2).minus(pointScaledTo), point.plus(pointScaledTo2).minus(pointScaledTo), point.minus(pointScaledTo2).plus(pointScaledTo), point.plus(pointScaledTo2).plus(pointScaledTo));
    }

    public static Rectangle fromRotatedRect(Point point, Point point2, float f2) {
        return new Rectangle(new Point(point.f132x - (point2.f132x / 2.0f), point.f133y - (point2.f133y / 2.0f)).rotatedAround(point, f2), new Point(point.f132x + (point2.f132x / 2.0f), point.f133y - (point2.f133y / 2.0f)).rotatedAround(point, f2), new Point(point.f132x - (point2.f132x / 2.0f), point.f133y + (point2.f133y / 2.0f)).rotatedAround(point, f2), new Point(point.f132x + (point2.f132x / 2.0f), point.f133y + (point2.f133y / 2.0f)).rotatedAround(point, f2));
    }

    public Point center() {
        return this.f134p0.plus(this.f135p1).plus(this.p2).plus(this.p3).times(0.25f);
    }

    public float getHeight() {
        return this.p2.minus(this.f134p0).length();
    }

    public float getWidth() {
        return this.f135p1.minus(this.f134p0).length();
    }

    public Rectangle(float f2, float f3, float f4, float f5) {
        Point point = new Point(f2, f3);
        float f6 = f4 + f2;
        Point point2 = new Point(f6, f3);
        float f7 = f3 + f5;
        super(point, point2, new Point(f2, f7), new Point(f6, f7));
    }

    public Rectangle(Point point, Point point2) {
        super(point, point.plus(point2.f132x, 0.0f), point.plus(0.0f, point2.f133y), point.plus(point2.f132x, point2.f133y));
    }

    @Override // android.filterfw.geometry.Quad
    public Rectangle scaled(float f2) {
        return new Rectangle(this.f134p0.times(f2), this.f135p1.times(f2), this.p2.times(f2), this.p3.times(f2));
    }

    private Rectangle(Point point, Point point2, Point point3, Point point4) {
        super(point, point2, point3, point4);
    }

    @Override // android.filterfw.geometry.Quad
    public Rectangle scaled(float f2, float f3) {
        return new Rectangle(this.f134p0.mult(f2, f3), this.f135p1.mult(f2, f3), this.p2.mult(f2, f3), this.p3.mult(f2, f3));
    }
}
