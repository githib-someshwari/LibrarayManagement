package com.pack1;



    public class Book
	{
	    private String id;
	    private String title;
	    private boolean isIssued;
	    private String author;
	    

public class Book {
	


	    public Book(String id, String title) 
	    {
	        this.id = id;
	        this.title = title;
	        this.isIssued = false;
	        this.author=author;
	        
	        
	    }

	    public String getId()
	    {
	    	return id;
	    }
	    public String getTitle()
	    { 
	    	return title; 
	    }
	    public boolean isIssued()
	    { 
	    	return isIssued;
	    }

	    public void issue() 
	    {
	    	this.isIssued = true; 
	    }
	    public void returnBook() 
	    { 
	    	this.isIssued = false;
	    }
	    public String getauthor()
	    { 
	    	return author; 
	    }
	    
}
	}


  

