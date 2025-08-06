package abstract_Prolbem;

import java.util.Scanner;

abstract class methods{
	abstract void validatePaymentDetails();
	abstract void processPayment();
	abstract void generateReceipt();
}
class CreditCard extends methods{
	public void validatePaymentDetails() {
		System.out.println("CreditCard-validatePaymentDetails");
	}
	public void processPayment() {
		System.out.println("CreditCard-processPayment");
	}
	public void generateReceipt() {
		System.out.println("CreditCard-generateReceipt");
	}
}
class DebitCard extends methods{
	public void validatePaymentDetails() {
		System.out.println("DebitCard-validatePaymentDetails");
	}
	public void processPayment() {
		System.out.println("DebitCard-processPayment");
	}
	public void generateReceipt() {
		System.out.println("DebitCard-generateReceipt");
	}
}
class DigitalVallets extends methods{
	public void validatePaymentDetails() {
		System.out.println("DigitalVallets-validatePaymentDetails");
	}
	public void processPayment() {
		System.out.println("DigitalVallets-processPayment");
	}
	public void generateReceipt() {
		System.out.println("DigitalVallets-generateReceipt");
	}
}

public class PaymentMethods {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("1.CreditCard\n2.DebitCard\n3.DigitalVallets");
		System.out.println("enter the choice:");
		int ch=sc.nextInt();
	switch(ch)
	{
	case 1:
		CreditCard c=new CreditCard();
		c.validatePaymentDetails();
		c.processPayment();
		c.generateReceipt();
		break;
	case 2:
		DebitCard d=new DebitCard();
		d.validatePaymentDetails();
		d.processPayment();
		d.generateReceipt();
		break;
	case 3:
		DigitalVallets d1=new DigitalVallets();
		d1.validatePaymentDetails();
		d1.processPayment();
		d1.generateReceipt();
		break;
		default:
			System.out.println("invalid");
			break;
	}
	}

}
