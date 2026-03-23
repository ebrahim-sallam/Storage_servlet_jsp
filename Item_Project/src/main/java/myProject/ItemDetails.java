package myProject;

public class ItemDetails 
{
	private int item_details_id;
	private String model;
	private String type;
	private String description;
	private int item_id;
	
	public ItemDetails()
	{
		
	}
	
	public ItemDetails(String model, String type, String description, int item_id) 
	{
		this.model = model;
		this.type = type;
		this.description = description;
		this.item_id = item_id;
	}

	public int getItem_details_id() 
	{
		return item_details_id;
	}
	
	public void setItem_details_id(int item_details_id) 
	{
		this.item_details_id = item_details_id;
	}
	
	public String getModel() 
	{
		return model;
	}
	
	public void setModel(String model) 
	{
		this.model = model;
	}
	
	public String getType() 
	{
		return type;
	}
	
	public void setType(String type) 
	{
		this.type = type;
	}
	
	public String getDescription() 
	{
		return description;
	}
	
	public void setDescription(String description) 
	{
		this.description = description;
	}
	
	public int getItem_id() 
	{
		return item_id;
	}
	
	public void setItem_id(int item_id) 
	{
		this.item_id = item_id;
	}
	
	
	
}
