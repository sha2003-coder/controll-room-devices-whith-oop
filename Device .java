public abstract class Device implements Contollabe
{
	private String name;
	private boolean isOn;
	public Device (String name)
	{
		this.name=name;
		this.isOn=false;
	}
	public String getname()
	
	{
		return name;
	}
	public void turnOn()
	{
		isOn=true;
	}
	public void turnOf()
	{
		isOn=false;
	}
	public String getststus()
	{
		return name+" is"+(isOn ? "on" : "off");
	}
	public abstract void performFunction();
}