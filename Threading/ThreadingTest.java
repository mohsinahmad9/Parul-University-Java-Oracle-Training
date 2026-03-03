class Test extends Thread 
{
	private String thname;
	public Test(String nm)
	{
		thname = nm;
	}
	public void run()
	{
		int i;
		for(i=1;i<=5;i++)
		{
			System.out.println(thname+" "+i);
		}
	}
}
class ThreadingTest
{
	public static void main(String[] jack)
	{
		Test t = new Test("Thread-1");
		Test t1 = new Test("Thread-2");
		t.start();
		t1.start();
	}
}


