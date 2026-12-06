class DiningPhilosophers {
    private Object[] forks = new Object[5];

    public DiningPhilosophers() {
        Arrays.fill(forks, new Object());
    }

    // call the run() method of any runnable to execute its code
    public void wantsToEat(int person,
                           Runnable pickLeftFork,
                           Runnable pickRightFork,
                           Runnable eat,
                           Runnable putLeftFork,
                           Runnable putRightFork) throws InterruptedException {
        int left = person;
        int right = (person + 1) % 5;

        // always acquire locks in same order to prevent deadlock
        int first = Math.min(left, right);
        int second = Math.max(left, right);

        // locks acquired over the reference of idx
        synchronized(forks[first]){
            synchronized(forks[second]){
                pickLeftFork.run();
                pickRightFork.run();

                eat.run();

                putLeftFork.run();
                putRightFork.run();
            }
        }
    }
}