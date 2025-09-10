package jebi;


interface vehicle
{
	void start();
}
class bike implements vehicle
{
	public void start()
	{
		System.out.println("Bike started");
	}
}
public class interfac {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		bike ob=new bike();
		ob.start();

	}

}
