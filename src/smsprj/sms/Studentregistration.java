package smsprj.sms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class Studentregistration 
{
	static HashMap<Integer, Student> sms = new HashMap<Integer, Student>();
	static Scanner sc = new Scanner(System.in);
	void addStudent()
	{
		System.out.println("Enter Student Details");
		System.out.println("Enter Student Id:");
		int id = sc.nextInt();
		System.out.println("Enter Student Name:");
		String name = sc.next();
		System.out.println("Enter Student USN:");
		String usn = sc.next();
		System.out.println("Enter Student Sem:");
		int sem = sc.nextInt();
		System.out.println("Enter Student Email:");
		String email = sc.next();
		System.out.println("Enter Student Contact:");
		Long contact = sc.nextLong();

		System.out.println("Enter Department Details");
		System.out.println("Enter Department Id:");
		int deptId = sc.nextInt();
		System.out.println("Enter Department Name:");
		String deptName = sc.next();
		
		Dept dpt = new Dept(deptId, deptName);
		Student std = new Student(id, name, usn, sem, email, contact, dpt);
		
		if(!sms.containsKey(id)) 
		{
			sms.put(id, std);
		}
		else 
		{
			System.out.println("Student Already Registered");
		}
	}
	
	void removeStudent(int stdId)
	{
		if(sms.containsKey(stdId)) 
		{
			sms.remove(stdId);
		}
		else 
		{
			System.out.println("No Student Name");
		}
		
	}
	
	Student searchStd(int stdId) 
	{
		return sms.get(stdId);
		
	}
	
	void printStd()
	{
		System.out.println(sms);
	}
	 
	List<Student> searchByDept(String dept)
	{
		List<Student> l = new ArrayList<Student>();
		for(Student st:sms.values())
		{
			if(st.getStdDept().getDeptName().equalsIgnoreCase(dept))
			{
				l.add(st);
			}
		}
		return l;		
	}

	public static void main(String[] args) 
	{
		Studentregistration s = new Studentregistration();
		while(true)
		{
			System.out.println("\n1.Add Student");
			System.out.println("\n2.Remove Student By Id");
			System.out.println("\n3.Search Student By Id");
			System.out.println("\n4.Print Student");
			System.out.println("\n5.Search By Department");
			System.out.println("\n6.Exit");
			System.out.println("Enter Your Choice");
            int ch=sc.nextInt();
            sc.nextLine();
            switch(ch)
            {
            case 1:
            {   
            	s.addStudent();
            	break;
            }
            case 2:
            {
            	System.out.println("Enter the Student Id");
            	int id = sc.nextInt();
            	s.removeStudent(id);
            	break;
            }
            case 3:
            {
            	System.out.println("Enter the Student Id");
            	int id = sc.nextInt();
            	Student std = s.searchStd(id);
            	if(std!=null)
            	{
            		System.out.println(std);
            	}
            	else
            	{
            		System.out.println("No Student found");
            	}
            }
            case 4:
            {
            	s.printStd();
            	break;
            }
            case 5:
            {    
            	System.out.println("Enter the Department");
            	String deptna = sc.next();
            	s.searchByDept(deptna);
            	break;     
            }
            case 6:
            {
            	System.out.println("Do You Want to exit?");
            	System.exit(0);
            	break;
            }
            }
		}
	}
}