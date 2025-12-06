public class Main {
    public static void main(String[] args) throws InterruptedException {
        ClockDisplay clock = new ClockDisplay();

        // Set waktu awal (opsional)
        // clock.setTime(12, 30, 45);

        while (true) {
            System.out.println(clock.getTime());
            Thread.sleep(1000); // delay 1 detik
            clock.timeTick();
        }
    }
}
