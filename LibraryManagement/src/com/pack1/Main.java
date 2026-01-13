
package com.pack1;

import java.util.Scanner;

public class Main 
{
    public static void main(String[] args) 
    {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        while (true)
        {
            System.out.println("\n1. Add Book\n2. Add Member\n3. Issue Book\n4. Return Book\n5. View Books\n6. View Members\n7. Exit");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) 
            {
                case 1:
                    System.out.print("Book ID: ");
                    String bId = scanner.nextLine();
                    System.out.print("Book Title: ");
                    String bTitle = scanner.nextLine();
                    System.out.print("Book author: ");
                    String bauthor = scanner.nextLine();
                    
                    library.addBook(new Book(bId, bTitle));
                    break;
                case 2:
                    System.out.print("Member ID: ");
                    String mId = scanner.nextLine();
                    System.out.print("Member Name: ");
                    String mName = scanner.nextLine();
                    library.addMember(new Member(mId, mName));
                    break;
                case 3:
                    System.out.print("Book ID to issue: ");
                    library.issueBook(scanner.nextLine(), scanner.nextLine());
                    break;
                case 4:
                    System.out.print("Book ID to return: ");
                    library.returnBook(scanner.nextLine());
                    break;
                case 5:
                    library.viewBooks();
                    break;
                case 6:
                    library.viewMembers();
                    break;
                case 7:
                    System.exit(0);
            }
        }
    }

}



