package payments;

import Features.Enums;
import Features.Enums.payment_Status;

public class DebitCard implements IPaymentMethod{
	@Override
	public payment_Status makePayment(int amount) {
		System.out.println("Made Payment using Debit Card");
		return Enums.payment_Status.SUCCESS;
	}

}
