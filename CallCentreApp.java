/*
*CallCentreApp.java
*author@S.Kirwan
*09/05/2024
*/
import javax.swing.JOptionPane;
public class CallCentreApp{
	public static void main(String args[]){
		String name, location, num;

		//declare objects
		CallCentre myCallCentre = new CallCentre();

		//input
		name = JOptionPane.showInputDialog(null, "Enter your name:");
		myCallCentre.setName(name);

		location = JOptionPane.showInputDialog(null, "Enter your location: ");
		myCallCentre.setLocation(location);

		num = JOptionPane.showInputDialog(null, "Enter your number: ");
		myCallCentre.setNum(num);

		//process
		myCallCentre.compute();

		//output
		name = myCallCentre.getName();
		location = myCallCentre.getLocation();
		num = myCallCentre.getNum();
		JOptionPane.showMessageDialog(null, "Your name is " +name+ ", your location is " +location+ ", and your customer number is " +num+ ", we will help you shortly");
	}
}

