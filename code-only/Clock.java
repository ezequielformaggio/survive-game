public class Clock {
    int time;

    public void advanceTime() throws InterruptedException {
        Thread.sleep(5000);
        System.out.println("Actual time..." + time);
        this.time++;
    }
}
