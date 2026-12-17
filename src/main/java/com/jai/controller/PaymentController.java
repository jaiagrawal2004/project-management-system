package com.jai.controller;

import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.jai.exception.ProjectException;
import com.jai.exception.UserException;
import com.jai.model.User;
import com.jai.response.PaymentLinkResponse;
import com.jai.service.UserService;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PaymentController {

	@Value("${razorpay.api.key}")
	private String apiKey;

	@Value("${razorpay.api.secret}")
	private String apiSecret;

	@Autowired
	private UserService userService;

	@PostMapping("/payments/{planType}")
	public ResponseEntity<PaymentLinkResponse> createPaymentLink(
			@PathVariable String planType,
			@RequestHeader("Authorization") String jwt)
			throws RazorpayException, UserException, ProjectException {

		User user = userService.findUserProfileByJwt(jwt);
		int amount = 799 * 100; // Convert to paise (INR)

		// Adjust amount based on plan type
		if (planType.equals("ANNUALLY")) {
			// Apply 30% discount for annual plan
			amount = (int) (amount * 0.7 * 12);
		}

		try {
			// Instantiate a Razorpay client with your key ID and secret
			RazorpayClient razorpay = new RazorpayClient(apiKey, apiSecret);

			// Create a JSON object with the payment link request parameters
			JSONObject paymentLinkRequest = new JSONObject();
			paymentLinkRequest.put("amount", amount);
			paymentLinkRequest.put("currency", "INR");
			paymentLinkRequest.put("reference_id", user.getId() + "_" + System.currentTimeMillis());

			// Create a JSON object with the customer details
			JSONObject customer = new JSONObject();
			customer.put("name", user.getFullName());
			customer.put("email", user.getEmail());
			paymentLinkRequest.put("customer", customer);

			// Create a JSON object with the notification settings
			JSONObject notify = new JSONObject();
			notify.put("email", true);
			paymentLinkRequest.put("notify", notify);

			// Set the reminder settings
			paymentLinkRequest.put("reminder_enable", true);

			// Set the callback URL and method
			paymentLinkRequest.put("callback_url", "http://localhost:5173/upgrade_plan/success?planType=" + planType);
			paymentLinkRequest.put("callback_method", "get");

			// Create the payment link using the paymentLink.create() method
			PaymentLink payment = razorpay.paymentLink.create(paymentLinkRequest);

			String paymentLinkId = payment.get("id");
			String paymentLinkUrl = payment.get("short_url");

			PaymentLinkResponse res = new PaymentLinkResponse(paymentLinkUrl, paymentLinkId);

			return new ResponseEntity<>(res, HttpStatus.ACCEPTED);

		} catch (RazorpayException e) {
			System.out.println("Error creating payment link: " + e.getMessage());
			throw new RazorpayException(e.getMessage());
		}
	}
}