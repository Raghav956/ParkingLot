package payments;

import features.Enums;

public interface IPaymentMethod {
	Enums.payment_Status makePayment(int amount);
}
