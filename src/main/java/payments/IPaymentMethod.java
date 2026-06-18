package payments;

import Features.Enums;

public interface IPaymentMethod {
	Enums.payment_Status makePayment(int amount);
}
