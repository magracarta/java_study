package thread.start;

public class BadThreadMain {
    public static void main(String[] args) {
        System.out.println(Thread.currentThread().getName()+" : main() start");
        System.out.println(Thread.currentThread().getName()+" : start() 호출전");
        HelloThread thread = new HelloThread();
        thread.run();
        System.out.println(Thread.currentThread().getName()+" : start() 호출후");
        System.out.println(Thread.currentThread().getName()+" : main() end");
    }
}
