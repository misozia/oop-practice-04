package session2_counter;

public class Main2 {
    static final int D = 4;

    public static void main(String[] args) {
        Counter c = new Counter(D);
        StepCounter s = new StepCounter(D, 10);
        LimitedCounter l = new LimitedCounter(D, D + 3);

        c.increment();
        s.increment();
        l.increment();

        System.out.println(c);
        System.out.println(s);
        System.out.println(l);

        Clicker clicker = new Clicker();
        clicker.click(c, 5);
        clicker.click(s, 5);
        clicker.click(l, 5);

        System.out.println(c);
        System.out.println(s);
        System.out.println(l);
    }
}
