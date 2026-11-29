class MyTask implements Runnable {
    @Override
    public void run() {
        System.out.println(" Child Thread Running ");
    }
}
public class ImplementRunnable {
    static void main(String[] args) {
        MyTask thread = new MyTask();
        Thread t = new Thread(thread);
//      System.out.println(" Main Thread ");
        t.start();
    }
}
