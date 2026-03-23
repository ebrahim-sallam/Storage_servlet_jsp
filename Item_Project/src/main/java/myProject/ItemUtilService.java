package myProject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.sql.DataSource;


public class ItemUtilService 
{
	private DataSource datasource;
	public ItemUtilService(DataSource datasource)
	{
		this.datasource = datasource;
	}
	
	public List<Item> getAllItems() throws SQLException
	{
		Connection connection = null;
		Statement statement = null;
		
		try 
		{
			connection = datasource.getConnection();
			statement = connection.createStatement();
			String sql = "select * from item order by id";
			ResultSet resultset = statement.executeQuery(sql);
			List<Item>items = new ArrayList();
			
			while(resultset.next())
			{
				Item item = new Item();
				
				item.setId(resultset.getInt("id"));
				item.setName(resultset.getString("name"));
				item.setPrice(resultset.getDouble("price"));
				item.setAmount(resultset.getInt("amount"));
				
				items.add(item);
			}
			
			return items;
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		finally
		{
			connection.close();
			statement.close();
		}
		return new ArrayList();
	}
	
	public List<AllDetails> getAllItemsDetails() throws SQLException
	{
		Connection connection = null;
		Statement statement = null;
		
		try 
		{
			connection = datasource.getConnection();
			statement = connection.createStatement();
			String sql = "SELECT * FROM ITEM i INNER JOIN ITEM_DETAILS idt ON (i.ID = idt.ITEM_ID)";
			ResultSet resultset = statement.executeQuery(sql);
			List<AllDetails>items = new ArrayList();
			
			while(resultset.next())
			{
				AllDetails alldetails = new AllDetails();
				
				alldetails.setId(resultset.getInt("id"));
				alldetails.setName(resultset.getString("name"));
				alldetails.setPrice(resultset.getDouble("price"));
				alldetails.setAmount(resultset.getInt("amount"));
				alldetails.setModel(resultset.getString("model"));
				alldetails.setType(resultset.getString("type"));
				alldetails.setDescription(resultset.getString("description"));
				
				items.add(alldetails);
			}
			
			return items;
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		finally
		{
			connection.close();
			statement.close();
		}
		return new ArrayList();
	}

	public void saveItem(Item item) throws SQLException
	{
		Connection connection = null;
		PreparedStatement pre_statement = null;
		
		try 
		{
			connection = datasource.getConnection();
			String sql = "Insert into item (name , price , amount)"
					+ "values(? , ? , ?)";
			pre_statement = connection.prepareStatement(sql);
			
			pre_statement.setString(1, item.getName());
			pre_statement.setDouble(2, item.getPrice());
			pre_statement.setInt(3, item.getAmount());
			
			pre_statement.execute();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		finally
		{
			connection.close();
			pre_statement.close();
		}
	}
	
	public void saveItemDetails(ItemDetails itemdetails) throws SQLException
	{
		Connection connection = null;
		PreparedStatement pre_statement = null;
		
		try 
		{
			connection = datasource.getConnection();
			String sql = "INSERT INTO ITEM_DETAILS (model , TYPE , DESCRIPTION , ITEM_ID)"
					+ "VALUES (? , ? , ? , ?)";
			pre_statement = connection.prepareStatement(sql);
			
			pre_statement.setString(1, itemdetails.getModel());
			pre_statement.setString(2, itemdetails.getType());
			pre_statement.setString(3, itemdetails.getDescription());
			pre_statement.setInt(4, itemdetails.getItem_id());
			
			pre_statement.execute();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		finally
		{
			connection.close();
			pre_statement.close();
		}
	}
	
	public Item findItemById(int id) throws SQLException
	{
		Connection connection = null;
		PreparedStatement pre_statement = null;
		
		try 
		{
			connection = datasource.getConnection();
			String sql = "select * from item where id=?";
			pre_statement = connection.prepareStatement(sql);
			
			pre_statement.setInt(1 , id);
			
			ResultSet resultset = pre_statement.executeQuery();
			
			Item item = new Item();
			if(resultset.next())		
			{
				item.setId(resultset.getInt("id"));
				item.setName(resultset.getString("name"));
				item.setPrice(resultset.getDouble("price"));
				item.setAmount(resultset.getInt("amount"));
			}
			return item;
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		finally
		{
			connection.close();
			pre_statement.close();
		}
		return null;
	}

	public void deleteItem(int id) throws SQLException
	{
		Connection connection = null;
		PreparedStatement pre_statement = null;
		
		try 
		{
			connection = datasource.getConnection();
			String sql = "Delete from item where id=?";
			pre_statement = connection.prepareStatement(sql);
			
			pre_statement.setInt(1 , id);
			
			pre_statement.execute();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		finally
		{
			connection.close();
			pre_statement.close();
		}
	}
	
	public void updateItem(Item item) throws SQLException
	{
		Connection connection = null;
		PreparedStatement pre_statement = null;
		
		try 
		{
			connection = datasource.getConnection();
			String sql = "Update item Set name=? , price=? , amount=? where id=?";
			pre_statement = connection.prepareStatement(sql);
			
			pre_statement.setString(1 , item.getName());
			pre_statement.setDouble(2 , item.getPrice());
			pre_statement.setInt(3 , item.getAmount());
			pre_statement.setInt(4 , item.getId());
			
			pre_statement.execute();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		finally
		{
			connection.close();
			pre_statement.close();
		}
	}
	
	
	
}