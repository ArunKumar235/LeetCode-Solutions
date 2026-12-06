class Foo {

    private boolean first = false;
    private boolean second = false;
    private boolean third = false;

    public Foo() {
        
    }

    public synchronized void first(Runnable printFirst) throws InterruptedException {
        while(first){
            wait();
        }
        // printFirst.run() outputs "first". Do not change or remove this line.
        printFirst.run();
        first = true;
        notifyAll();
    }

    public synchronized void second(Runnable printSecond) throws InterruptedException {
        while(!first || second){
            wait();
        }
        // printSecond.run() outputs "second". Do not change or remove this line.
        printSecond.run();
        second = true;
        notifyAll();
    }

    public synchronized void third(Runnable printThird) throws InterruptedException {
        while(!(first && second) || third){
            wait();
        }
        // printThird.run() outputs "third". Do not change or remove this line.
        printThird.run();
        third = true;
        notifyAll();
    }
}