interface MainAnimal
{
	public abstract void eat();
		
	public abstract void sleep();
		
	public abstract void move();
}
abstract class Animal implements MainAnimal
{
		public void eat()
		{
			System.out.println("eating");
		}
		public void sleep()
		{
			System.out.println("sleeping");
		}
		public abstract void move();
}
class Dog extends Animal
{
		public void move()
		{
			System.out.println("walk or run");
		}
}
class Fish extends Animal
{
		public void move()
		{
			System.out.println("swimming");
		}
}
class Bird extends Animal
{
		public void move()
		{
			System.out.println("Flying");
		}
}
class Snake extends Animal
{
		public void move()
		{
			System.out.println("Crawling");
		}
}
class Dragon implements MainAnimal
{
	public void eat()
	{
		System.out.println("eat like dragon");
	}
	public void sleep()
	{
		System.out.println("sleep like dragon");
	}
	public void move()
	{
		System.out.println("move like dragon");
	}
}
class Trainer
{
	public void teach(MainAnimal d)
	{
		d.eat();
		d.sleep();
		d.move();
	}
}
class TestAbstraction
{
	public static void main(String[] args)
	{
		Trainer dt = new Trainer();
		Dog d = new Dog();
		Snake s = new Snake();
		Fish f = new Fish();
		Dragon dg = new Dragon();
		dt.teach(dg);
	}
}