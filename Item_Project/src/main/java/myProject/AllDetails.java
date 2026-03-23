package myProject;

public class AllDetails extends ItemDetails
{
	private int id;
	private String name;
	private double price;
	private int amount;
	
	
	
	public AllDetails() 
	{
		
	}

	public int getId() 
	{
		return id;
	}
	
	public void setId(int id) 
	{
		this.id = id;
	}
	
	public String getName() 
	{
		return name;
	}
	
	public void setName(String name) 
	{
		this.name = name;
	}
	
	public double getPrice() 
	{
		return price;
	}
	
	public void setPrice(double price) 
	{
		this.price = price;
	}
	
	public int getAmount() 
	{
		return amount;
	}
	
	public void setAmount(int amount) 
	{
		this.amount = amount;
	}
}
