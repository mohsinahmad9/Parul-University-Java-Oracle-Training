class DataProcessorTask implements Runnable {
    private String datasetName;
    public DataProcessorTask(String name) { this.datasetName = name; }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " is processing " + datasetName);
    }
}

public class RunnableDemo2 {
    public static void main(String[] args) {
		DataProcessorTask pt1 = new DataProcessorTask("Dataset_A");
		DataProcessorTask pt2 = new DataProcessorTask("Dataset_B");
        Thread t1 = new Thread(pt1);
        Thread t2 = new Thread(pt2);
        
        t1.start(); // Transitions from NEW to RUNNABLE
        t2.start();
    }
}