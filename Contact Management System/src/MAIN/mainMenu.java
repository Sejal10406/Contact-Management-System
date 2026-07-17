package MAIN;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

import classes.Contact;


class ExceptionInvalidData extends Exception
{
	public ExceptionInvalidData(String msg)
	{
		super(msg);
	}
}

public class mainMenu {
	
	
	public static int MenuOptions(Scanner sc)
	{
		System.out.println("0. Exit\n1. Add Contact.\n"
				+ "2. Display All Contacts.\n"
				+ "3. Search Contact by name.\n"
				+ "4. Delete Contact.\n"
				+ "5. Sort Contacts by Name.\n"
				+ "6. Display Contacts by Category.\n"
				+ "7. Show Contact Statistics.\n");
		System.out.print("Enter your choice: ");
		return sc.nextInt();
		
	}
	
	public static void display(Collection<Contact> e)
	{
		for(Contact c : e)
		{
			System.out.println(c);
		}
	}
	
	public static void menu() throws ExceptionInvalidData
	{
		Scanner sc = new Scanner(System.in);
		
		List<Contact> cont = new ArrayList<>();
		
			int ch;
			while((ch = MenuOptions(sc))!=0)
			{
				
				try {
					switch (ch) {
					case 1:
						System.out.print("Enter contact id: ");
						int id = sc.nextInt();
						if(id<0) {
							throw new ExceptionInvalidData("Contact Id must be greater than 0");
						 }
						
						System.out.print("Enter name: ");
						String name1 = sc.next();
						if(name1==null || name1=="") {
							throw new ExceptionInvalidData("Name cannot be null or empty");
						 }
						
						System.out.print("Enter mobile no.: ");
						String mob = sc.next();
						if(mob.length()!=10)
						{
							throw new ExceptionInvalidData("Mobile Number must contain exactly 10 digits.");
						}
						
						System.out.print("Enter category of contact(Family, Friend, or Office): ");
						String cate = sc.next();
						if(cate.equals("Family") && cate.equals("Friend") && cate.equals("Office"))
						{
							throw new ExceptionInvalidData("Category must be either Family, Friend, or Office");
						}
						
						cont.add(new Contact(id,name1,mob,cate));
						
						break;
		
					case 2:
						display(cont);
						break;
						
					case 3:
						System.out.print("Enter name to search contact: ");
						String na = sc.next();
						Contact c = new Contact();
						c.setName(na);
		//				System.out.println(cont.contains(c));
						
						if(cont.contains(c))
						{
							System.out.println("Contact is Present");
						}
						else
						{
							System.out.println("Contact is not Present");
						}
						
						break;
						
					case 4:
						System.out.print("Enter id to remove contact: ");
						int idd = sc.nextInt();
						Contact c1 = new Contact();
						c1.setContactId(idd);
						if(cont.contains(c1))
						{
							cont.remove(c1);
						}
						
						break;
						
					case 5:
						class ContactNameComparator implements Comparator<Contact>
						{
							@Override
							public int compare(Contact o1, Contact o2) {
								return o1.name.compareTo(o2.name);
							}
						}
						
						Collections.sort(cont,new ContactNameComparator());
						display(cont);
						break;
						
						
					case 6:
						System.out.print("Enter category search contact: ");
						String category = sc.next();
		
						for(Contact c4: cont)
						{
							if(category.equals(c4.getCategory()))
							{
								System.out.println(c4);
							}
						}
						
						break;
						
					case 7:
						int facnt=0,frcnt=0,ofcnt=0;
						for(Contact c4: cont)
						{
							String category1="Family";
							
							if(category1.equals(c4.getCategory()))
							{
								System.out.println(c4);
								facnt++;
							}
							
							String category2="Friend";
							if(category2.equals(c4.getCategory()))
							{
								System.out.println(c4);
								frcnt++;
							}
							
							String category3="Office";
							if(category3.equals(c4.getCategory()))
							{
								System.out.println(c4);
								ofcnt++;
							}
		
						}
						System.out.println("Contact Statistics");
						System.out.println("Total number of Contacts: "+cont.size());
						System.out.println("Number of Family Contacts: "+facnt);
						System.out.println("Number of Friend Contacts: "+frcnt);
						System.out.println("Number of Office Contacts: "+ofcnt);
						break;
						
					default:
						System.out.println("Invalid Choice");
						break;
					}
				}catch (Exception e) {
					e.printStackTrace();
				}
				
			}
	}
}
