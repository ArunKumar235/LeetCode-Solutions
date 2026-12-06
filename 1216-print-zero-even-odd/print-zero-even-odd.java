class ZeroEvenOdd {
    private int n;
    private int i = 1;
    
    public ZeroEvenOdd(int n) {
        this.n = n;
    }

    // printNumber.accept(x) outputs "x", where x is an integer.
    public synchronized void zero(IntConsumer printNumber) throws InterruptedException {
        while(i <= 2*n){
            while(i <= 2*n && i % 2 == 0){
                wait();
            }
            if(i <= 2*n){
                printNumber.accept(0);
                i++;
                notifyAll();
            }
        }
    }

    public synchronized void even(IntConsumer printNumber) throws InterruptedException {
        while(i <= 2*n){
            while(i <= 2*n && (i % 2 == 1 || (i/2) % 2 == 1)){
                wait();
            }
            if(i <= 2*n){
                printNumber.accept(i/2);
                i++;
                notifyAll();
            }
        }
    }

    public synchronized void odd(IntConsumer printNumber) throws InterruptedException {
        while(i <= 2*n){
            while(i <= 2*n && (i % 2 == 1 || (i/2) % 2 == 0)){
                wait();
            }
            if(i <= 2*n){
                printNumber.accept(i/2);
                i++;
                notifyAll();
            }
        }
    }
}