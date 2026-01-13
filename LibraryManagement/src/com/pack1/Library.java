package com.pack1;

import java.util.*;

	public class Library 
	{
	    private Map<String, Book> books = new HashMap<>();
	    private Map<String, Member> members = new HashMap<>();
	    private Map<String, String> issuedBooks = new HashMap<>();

	    public void addBook(Book book)
	    {
	        books.put(book.getId(), book);
	    }

	    public void addMember(Member member) 
	    {
	        members.put(member.getId(), member);
	    }

	    public void issueBook(String bookId, String memberId) 
	    {
	        Book book = books.get(bookId);
	        if (book != null && !book.isIssued()) 
	        {
	            book.issue();
	            issuedBooks.put(bookId, memberId);
	            System.out.println("Book issued successfully.");
	        } 
	        
	        else 
	        {
	            System.out.println("Book is not available.");
	            
	        }
	    }

	    public void returnBook(String bookId)
	    {
	        Book book = books.get(bookId);
	        
	        if (book != null && book.isIssued())
	        {
	            book.returnBook();
	            issuedBooks.remove(bookId);
	            System.out.println("Book returned.");
	        }
	        else 
	        {
	            System.out.println("Book was not issued.");
	        }
	    }

	    public void viewBooks() 
	    {
	        for (Book book : books.values()) 
	        {
	            System.out.println(book.getId() + ": " + book.getTitle() + " - " + (book.isIssued() ? "Issued" : "Available"));
	        }
	    }

	    public void viewMembers()
	    {
	        for (Member member : members.values()) 
	        {
	            System.out.println(member.getId() + ": " + member.getName());
	        }
	    }
	}
	    
	        		

    