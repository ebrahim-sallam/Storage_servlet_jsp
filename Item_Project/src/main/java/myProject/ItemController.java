package myProject;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.sql.DataSource;
import jakarta.annotation.Resource;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/ItemController")
public class ItemController extends HttpServlet
{
	@Resource(name="jdbc/web_item")
	private DataSource datasource;
 
	private ItemUtilService itemutilservice;
	
	@Override
	public void init() throws ServletException
	
	{
		itemutilservice = new ItemUtilService(datasource);
	}



	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		String finalAction = request.getParameter("action");
		
		if(finalAction == null)
		{
			finalAction = "Show_Items";
		}
		
		switch(finalAction)
		{
			case "Add" :addItem(request , response);
			break;
			case "Show_Items" :loadItems(request , response);
			break;
			case "Find_Item" :loadItem(request , response);
			break;
			case "Update" :updateItem(request , response);
			break;
			case "Delete" :deleteItem(request , response);
			break;
			case "Add_Item_Details": addItemDetails(request , response);
			break;
			case "Load_Item_Details": loadItemDetails(request , response);
			break;
			default:loadItems(request , response);
		}
	}
	
	

	void addItem(HttpServletRequest request, HttpServletResponse response)
	{	
		try 
		{
			String name = request.getParameter("name");
			double price = Double.parseDouble(request.getParameter("price"));
			int amount = Integer.parseInt(request.getParameter("amount"));
			
			Item item = new Item(name , price , amount);
			
			itemutilservice.saveItem(item);
			
			loadItems(request, response);
			
			RequestDispatcher requestdispatcer = request.getRequestDispatcher("/show-items.jsp");
			requestdispatcer.forward(request, response);
		} 
		catch (Exception e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	void loadItems(HttpServletRequest request, HttpServletResponse response)
	{
		try 
		{
			List<Item>items = itemutilservice.getAllItems();
			
			request.setAttribute("all_Items", items);
			
			RequestDispatcher requestdispatcer = request.getRequestDispatcher("/show-items.jsp");
			requestdispatcer.forward(request, response);
		} 
		catch (Exception e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	void loadItem(HttpServletRequest request, HttpServletResponse response)
	{
		try 
		{
			int id = Integer.parseInt(request.getParameter("id"));
			
			Item item = itemutilservice.findItemById(id);
			
			request.setAttribute("existed_Item", item);
			
			RequestDispatcher requestdispatcer = request.getRequestDispatcher("/update-item.jsp");
			requestdispatcer.forward(request, response);
		} 
		catch (Exception e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	void deleteItem(HttpServletRequest request, HttpServletResponse response)
	{
		try 
		{
			int id = Integer.parseInt(request.getParameter("id"));
			
			itemutilservice.deleteItem(id);
			
			loadItems(request, response);
		} 
		catch (SQLException e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	void updateItem(HttpServletRequest request, HttpServletResponse response)
	{	
		try 
		{
			int id = Integer.parseInt(request.getParameter("id"));
			String name = request.getParameter("name");
			double price = Double.parseDouble(request.getParameter("price"));
			int amount = Integer.parseInt(request.getParameter("amount"));
			
			Item item = new Item(id , name , price , amount);
			
			itemutilservice.updateItem(item);
			
			loadItems(request, response);
		} 
		catch (Exception e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	void addItemDetails(HttpServletRequest request, HttpServletResponse response)
	{	
		try 
		{
			String model = request.getParameter("model");
			String type = request.getParameter("type");
			String description = request.getParameter("description");
			int item_id = Integer.parseInt(request.getParameter("id"));
			
			ItemDetails itemdetails = new ItemDetails(model, type, description, item_id);
			
			itemutilservice.saveItemDetails(itemdetails);
			
			loadItems(request, response);
		} 
		catch (Exception e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	void loadItemDetails(HttpServletRequest request, HttpServletResponse response)
	{
		try 
		{
			List<AllDetails>items = itemutilservice.getAllItemsDetails();
			
			request.setAttribute("item_detail",items);
			
			RequestDispatcher requestdispatcer = request.getRequestDispatcher("/show-items-details.jsp");
			requestdispatcer.forward(request, response);
		} 
		catch (Exception e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}