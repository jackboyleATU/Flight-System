// Jack Boyle
package ie.atu.flight;

import java.io.Serializable;

import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import ie.atu.serialize.EmployeeSerializer;

public class Employee extends Person implements Payable, Serializable{
	

	//Employee inherits name&phoneNo from Person
	//private Date dateOfBirth;
	//private Date startDate;
	private double salary;
	private int accountNumber;
	public static int nextAccountNumber = 10000; //make sure the static variable is public so that the serializer can update it on serialization.
	
	public Employee() {
		super();
		//dateOfBirth = null;
		//startDate = null;
		salary = 0;
		accountNumber = nextAccountNumber++;
	}
	
	public Employee(Name name,String phoneNumber, double salary) {
		super(name,phoneNumber);
		//this.dateOfBirth = dateOfBirth;
		//this.startDate = startDate;
		this.salary = salary;
		this.accountNumber = nextAccountNumber++;
	}
	
	public String toString() {
		return "Acc No: " + accountNumber + " | " + name + " | Salary: €" + salary;
	}
	
	public Name getName() {return name;}
	public void setName(Name name) {this.name = name;}
	
	public String getPhoneNo() {return phoneNumber;}
	public void setPhoneNo(String phoneNumber) {this.phoneNumber = phoneNumber;}
	
	/*
	 * public Date getDateOfBirth() {return dateOfBirth;} public void
	 * setDateOfBirth(Date dateOfBirth) {this.dateOfBirth = dateOfBirth;}
	 */
	
	public double getSalary() {return salary;}
	public void setSalary(int salary) {this.salary = salary;}

	public int getAccountNumber() {return accountNumber;}
	
	@Override
	public double calculatePay(double taxPercentage) {
		double pay;
		double tax;
		pay = salary / 12;
		tax = pay * (taxPercentage / 100);
		pay -= tax;
		
		return pay;
	}
	
	@Override
	public double incrementSalary(double incrementAmount) {
		double newSalary = salary + incrementAmount;
		if(newSalary <= 150000) {
			salary += incrementAmount;
		}
		return salary;
	}
	
	public boolean read(){
		
			//Create the input box to allocate variables..
	      JTextField txtEmployeeNumber = new JTextField();
	      txtEmployeeNumber.setText(String.valueOf(this.getAccountNumber()));
	      
	      String titles[] = {"Mr", "Ms", "Mrs", "Miss"};
	      JComboBox title = new JComboBox(titles);
	      title.setSelectedItem(this.name.getTitle());
	      
	      JTextField txtFirstName = new JTextField();
	      txtFirstName.setText(this.name.getForename()); //Ensure any existing information of the object is in the text box.
	      JTextField txtSurname = new JTextField();
	      txtSurname.setText(this.name.getSurname());
	      JTextField txtPhoneNumber = new JTextField();
	      txtPhoneNumber.setText(this.getPhoneNo());
	      JTextField txtSalary = new JTextField();
	      txtSalary.setText(String.valueOf(this.getSalary()));

	      Object[] message = {
	          "Employee Number:", txtEmployeeNumber,
	          "Title:", title,
	          "First Name:", txtFirstName,
	          "Surname:", txtSurname,
	          "Phone Number:", txtPhoneNumber,
	          "Salary:", txtSalary,
	      };

	      JDialog dialog = new JDialog();
	      dialog.setAlwaysOnTop(true);    
	      int option = JOptionPane.showConfirmDialog(dialog, message, "Enter book details", JOptionPane.OK_CANCEL_OPTION);

	      if (option == JOptionPane.OK_OPTION){
	    	  //Ok clicked. Allocate variables.
	    	  this.accountNumber = Integer.parseInt(txtEmployeeNumber.getText());
	          this.name = new Name(title.getSelectedItem().toString(), txtFirstName.getText(), txtSurname.getText());
	          this.phoneNumber = txtPhoneNumber.getText();
	          this.salary = Double.parseDouble(txtSalary.getText());
	          return true;
	      }   
	      else
	         // Cancel clicked. Reset nextAccountNumber.
	    	 nextAccountNumber -= 1;
	         return false;
	   	}
}
