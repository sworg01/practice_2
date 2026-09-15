package practice2;

public class mathEquations {
    public static void main(String[] args) {
        equation7();
        equation17();
        equation27();
    }

    // y = (4 * ch(sqrt(|a / b|)) + 3 * arccos(d)) ^ c
    public static void equation7() {
        double a = -3.45;
        double b = 2.34;
        double c = 1.45;
        double d = 0.83;
        double y = Math.pow(4 * Math.cosh(Math.sqrt(Math.abs(a / b))) + 3 * Math.acos(d), c);
        System.out.println("Відповідь до 1-го рівняння: y = " + y);
    }

    // y = 2 * sqrt(tg|a + c|) + ln(b) / c^d
    public static void equation17() {
        double a = -1.49;
        double b = 23.4;
        double c = 1.23;
        double d = 2.254;
        double y = 2 * Math.sqrt(Math.tan(Math.abs(a + c))) + Math.log(b) / Math.pow(c, d);
        System.out.println("Відповідь до 2-го рівняння: y = " + y);
    }

    // y = sin(a^(-b)) + 3 * arccos(-sqrt(c / d))
    public static void equation27() {
        double a = 0.478;
        double b = -1.26;
        double c = 2.68;
        double d = 18.24;
        double y = Math.sin(Math.pow(a, -b)) + 3 * Math.acos(-Math.sqrt(c / d));
        System.out.println("Відповідь до 3-го рівняння: y = " + y);
    }
}
