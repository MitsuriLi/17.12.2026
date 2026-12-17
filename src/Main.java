public class Main {
    public static void main(String[] args) {
        Point a = new Point(0, 0);
        Point b = new Point(3, 4);

        System.out.println("Точка A: " + a);
        System.out.println("Точка B: " + b);
        System.out.printf("Расстояние: %.1f%n", a.distanceTo(b));
        System.out.println("a.equals(b): " + a.equals(b));
        System.out.println("a.equals(new Point(0,0)): " + a.equals(new Point(0, 0)));
        System.out.println("Всего создано точек: " + Point.getCount());
    }
}
