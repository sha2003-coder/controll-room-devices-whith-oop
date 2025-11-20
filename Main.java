public class Main
{
	public static void main(String args[])
	{
		Room livingroom=new Room();
		Fan fan=new Fan(4,"a1");
		Light light=new Light(50,"b2");
		
		livingroom.addDevices(light);
		livingroom.addDevices(fan);
		
		livingroom.activeAll();
		livingroom.showAllDevices();
	}	
}