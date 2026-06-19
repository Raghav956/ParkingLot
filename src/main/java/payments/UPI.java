package payments;

import features.Enums;
import features.Enums.payment_Status;

public class UPI implements IPaymentMethod {

	@Override
	public payment_Status makePayment(int amount) {
		System.out.println("Made Payment using UPI");
		return Enums.payment_Status.SUCCESS;
	}
}
