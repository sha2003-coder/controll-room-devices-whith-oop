import java.util.ArrayList;
import java.util.List;
public class Room 
{
	private List <Device> device;
	public Room()
	{
		device=new ArrayList<>();
	}
	public void addDevices(Device d)
	{
		device.add(d);
	}
	
	public void activeAll()
	{
		
		for(Device d:device)
		{
			d.performFunction();
			d.turnOn();
			
		}
			
		
	}
	public void showAllDevices()
	{
		System.out.println("\n ---new device in room-----");
		for(Device d:device)
		{
			System.out.println(d.getststus());
		}
	}
	
}