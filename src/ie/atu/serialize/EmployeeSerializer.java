// Jack Boyle

package ie.atu.serialize;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
import javax.swing.JOptionPane;

import ie.atu.flight.Employee;

public class EmployeeSerializer {
   private ArrayList<Employee> employees;
	
   private final String FILENAME = "employees.bin";	
   private File employeesFile;	
	
   // Default Constructor
   public EmployeeSerializer(){
      // Construct EmployeeList ArrayList
      employees = new ArrayList<Employee>();

      // TODO Construct employeesFile and physically create the File
      employeesFile = new File(FILENAME);
      try {
		employeesFile.createNewFile();
      } 
      catch (IOException e) {
    	// TODO Auto-generated catch block
		e.printStackTrace();
		}
   }	

   /////////////////////////////////////////////////////////////
   // Method Name : add()                                     //
   // Return Type : void                                      //
   // Parameters : None                                       //
   // Purpose : Reads one Employee record from the user       //
   //           and adds it to the ArrayList called employees //
   /////////////////////////////////////////////////////////////
   public void add(){ 
      // Create an Employee object
      Employee employee = new Employee();
 
      // TODO - Update add() so it checks if Cancel was clicked when reading Employee
       
      // Read its details
      // And add it to the employees ArrayList
      if(employee.read())
    	  employees.add(employee);	
   }

   ///////////////////////////////////////////////////////
   // Method Name : list()                              //
   // Return Type : void                                //
   // Parameters : None                                 //
   // Purpose : Lists all Employee records in employees //
   ///////////////////////////////////////////////////////		
   public void list(){
      String employeesToList="";

      if(!employees.isEmpty()) {
         // for every Employee object in employees
         for(Employee tmpEmployee : employees) {
            // add it to employeesToList and
            employeesToList+=tmpEmployee;
            // add a newline
            employeesToList+="\n";
         }
			
         // Display employeesToList in a messageDialog
         JOptionPane.showMessageDialog(null, employeesToList, "EMPLOYEE LIST", JOptionPane.INFORMATION_MESSAGE);	
      }
      else
         // Display "No Employees stored..." in messageDialog
         JOptionPane.showMessageDialog(null, "No Employees to list.", "EMPLOYEE LIST", JOptionPane.INFORMATION_MESSAGE);	
   }	

   ////////////////////////////////////////////////////////////////
   // Method Name : view()                                       //
   // Return Type : Employee                                     //
   // Parameters : None                                          //
   // Purpose : Displays the required Employee record on screen  //
   //         : And returns it, or null if not found             //   
   ////////////////////////////////////////////////////////////////	
   public Employee view(){
      // TODO - Write the code for view()
	   try {
		   String employeeToViewAsString=JOptionPane.showInputDialog("Employee Number:");
		   int employeeToView=Integer.parseInt(employeeToViewAsString);
	   
		   for(Employee e : employees) {
			   if (e.getAccountNumber() == employeeToView) {
				   JOptionPane.showMessageDialog(null, e);
				   
				   return e;
			   }
		   }
		   JOptionPane.showMessageDialog(null, "There is no employee with that number");
		   return null;
	   }
	   catch(Exception e) {
		   JOptionPane.showMessageDialog(null,  "Invalid employee number");
		   return null;
	   }
   }
	
   ///////////////////////////////////////////////////////////////////
   // Method Name : delete()                                        //
   // Return Type : void                                            //
   // Parameters : None                                             //
   // Purpose : Deletes the required Employee record from employees //
   ///////////////////////////////////////////////////////////////////	
   public void delete(){
      // TODO - Write the code for delete()
	   try {
		   Employee employeeToRemove = view();
		   if(employeeToRemove != null) {
			   employees.remove(employeeToRemove);
		   }
	   }
	   catch(Exception e) {
		   JOptionPane.showMessageDialog(null,  "Invalid employee number");
	   }
   }

   ///////////////////////////////////////////////////////////////
   // Method Name : edit()                                      //
   // Return Type : void                                        //
   // Parameters : None                                         //
   // Purpose : Edits the required Employee record in employees //
   ///////////////////////////////////////////////////////////////	
   public void edit(){
      // TODO - Write the code for edit()
	   try {
		   String employeeToEditAsString=JOptionPane.showInputDialog("Employee Number:");
		   int employeeToEdit=Integer.parseInt(employeeToEditAsString);
		   boolean found = false;
	   
		   for(Employee e : employees) {
			   if (e.getAccountNumber() == employeeToEdit) {
				   e.read();
				   found = true;
			   }
		   }
		   if(!found) {
			   JOptionPane.showMessageDialog(null, "No employee with that number found.");
		   }
	   }
	   catch(Exception e) {
		   JOptionPane.showMessageDialog(null,  "Invalid employee number");
	   }
   }
	
   // This method will serialize the employees ArrayList when called, 
   // i.e. it will write employees to a file called employees.bin
   public void serializeEmployees(){
      // TODO - Write the code for serializeEmployees()
	   ObjectOutputStream os=null;
	      try {
	         // Serialize the ArrayList...
	         FileOutputStream fileStream = new FileOutputStream(employeesFile);		
	         os = new ObjectOutputStream(fileStream);				
	         os.writeObject(employees);
			}
	      catch(FileNotFoundException fNFE){
	         System.out.println("Cannot create file to store employees.");
	      }
	      catch(IOException ioE){
	         System.out.println("Cannot write to " + FILENAME + ".");
	      }
	      finally {
	         try {
	            os.close();
	         }
	         catch(IOException ioE){
	            System.out.println(ioE.getMessage());
	         }
	      }	
   }

   // This method will deserialize the Employees ArrayList when called, 
   // i.e. it will restore the employees ArrayList from the file employees.bin
   public void deserializeEmployees(){
      ObjectInputStream is=null;

      if( employeesFile.length() != 0) {	   // if there employeesFile is not empty	
         try {
            // Deserialize the ArrayList...
            FileInputStream fileStream = new FileInputStream(employeesFile);
				
            is = new ObjectInputStream(fileStream);
						
            employees = (ArrayList<Employee>)is.readObject();
          
            is.close();
         }
         catch(FileNotFoundException e){
            System.out.println("Cannot open file " + employeesFile.getName() + ".");
         }
         catch(IOException e){
            System.out.println("Cannot read from " + employeesFile.getName() + ".");
         }
         catch(ClassNotFoundException e){
            System.out.println("Employee class not found during deserialization.");
         }
      }
      int highestEmployeeNumber = 0;
      
      for(Employee e : employees) {
    	  if (e.getAccountNumber() > highestEmployeeNumber) {
    		  highestEmployeeNumber = e.getAccountNumber();
    	  }
      }
      if (highestEmployeeNumber != 0) {
    	  Employee tmpEmp = new Employee();
    	  highestEmployeeNumber++;
    	  tmpEmp.nextAccountNumber = highestEmployeeNumber;
      }
   }
}
