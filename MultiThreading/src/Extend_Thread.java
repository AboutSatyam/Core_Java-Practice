class MyThread extends Thread {
    @Override
    public void run() {
        System.out.println(" Child Thread Running ");
    }
}

public class Extend_Thread {
    static void main(String[] args) {

        MyThread thread = new MyThread();
        thread.start();
        System.out.println(" Main Thread ");
    }
}
