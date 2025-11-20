public class Fan extends Device
{
	private int speed;
	public Fan(int speed,String name)
	{
		
		super(name);
		if(speed<5 &&speed>0)
		{
			this.speed=speed;
		}
		else
		{
			System.out.println("speed is only 1-5");
	    }
		
	}
	// public int getspeed()
	
	// {
		// if(speed<5 &&speed>0)
		// {
			// return speed;
		// }
		// else
		// {
			// return 3;
	    // }
	// }
	public void performFunction()
	{
		
			System.out.println("fan "+ super.getname()+" is spin at="+this.speed);
		
		
	}
}