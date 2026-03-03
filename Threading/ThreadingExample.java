class Numbers implements Runnable
{
	private String datasetName;
	public Numbers(String nm)
	{
			datasetName = nm;
	}
	public void run()
	{
		for(int i=1;i<=5;i++)
		{
			System.out.println(Thread.currentThread().getName()+" is Processing "+i+" "+datasetName);
		}
	}
}
public class ThreadingExample 
{
	public static void main(String[] args)
	{
		
		Thread th = new Thread(new Numbers("t1"));
		Thread th2 = new Thread(new Numbers("t2"));
		th.start();
		th2.start();
	}
}