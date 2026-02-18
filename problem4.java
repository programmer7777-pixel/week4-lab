class MathTool{
    private int num;

    public MathTool(int n){
        num=n;
    }


    public int Recursive(int num){
        if(num==1 || num==0) return 1;
        return num*Recursive(num-1);
    }

    public int Iterative(int num){
        int product=1;
        for(int i=1; i<num; i++){
            product=product*i;
        }
        return product;
    }
}

class StopWatch {
    private long startTime;
    private long endTime;
    public StopWatch() {
        startTime = System.currentTimeMillis();
    }
    public long getStartTime() {
        return startTime;
    }
    public long getEndTime() {
        return endTime;
    }
    public void start() {
        startTime = System.currentTimeMillis();
    }
    public void stop() {
        endTime = System.currentTimeMillis();
    }
    public long getElapsedTime() {
        return endTime - startTime;
    }
}

public class problem4 {

    public static void main(String[] args) {

        StopWatch stopwatch = new StopWatch();
        MathTool math=new MathTool(20);


        stopwatch.start();
        for (int i = 0; i < 1_000_000; i++) {
            math.Recursive(20);
        }
        stopwatch.stop();
        long recursiveTime = stopwatch.getElapsedTime();

        stopwatch.start();
        for (int i = 0; i < 1_000_000; i++) {
            math.Iterative(20);
        }
        stopwatch.stop();
        long iterativeTime = stopwatch.getElapsedTime();

        System.out.println("Recursive time: " + recursiveTime + " ms");
        System.out.println("Iterative time: " + iterativeTime + " ms");
    }
}