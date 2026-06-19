package payments;

import features.Enums;
import features.Enums.payment_Status;

public class CreditCard implements IPaymentMethod{

	@Override
	public payment_Status makePayment(int amount) {
		System.out.println("Made Payment using Credit Card");
		return Enums.payment_Status.SUCCESS;
	}
	

}
