public class LambdaThread {
    static void main(String[] args) {
        Runnable task = () -> {
            System.out.println("Child Thread From lambda ");
        };
        Thread t = new Thread(task);
        System.out.println("Main Method ");
        t.start();

    }
}
