public class Light extends Device
{
	private int brightness;
	public Light(int brightness,String name)
	{
		
		super(name);
		if(brightness<100 && brightness>0)
		{
			this.brightness=brightness;
		}
		else 
		{
			System.out.println("brightness is 0-100 only");
			
		}
		
	}
	// public int getbrightness()
	
	// {
		// if(brightness<100 && brightness>0)
		// {
			// return brightness;
		// }
		// else 
		// {
			// System.out.println("brightness is 0-100 only");
			// return 25;
		// }
		
	// }
	public void performFunction()
	
	{
		
			System.out.println("light "+ super.getname()+" is shining at="+this.brightness);
		
	}
}