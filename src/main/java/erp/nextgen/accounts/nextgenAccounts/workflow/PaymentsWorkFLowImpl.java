package erp.nextgen.accounts.nextgenAccounts.workflow;

import java.time.Duration;
import java.util.Map;

import erp.nextgen.accounts.nextgenAccounts.activity.PaymentsActivity;
import io.temporal.activity.ActivityOptions;
import io.temporal.common.RetryOptions;
import io.temporal.workflow.Workflow;

public class PaymentsWorkFLowImpl implements PaymentsWorkFlow {

	private String status;

	private final RetryOptions retryoptions = RetryOptions.newBuilder().setInitialInterval(Duration.ofSeconds(5))
			.setMaximumInterval(Duration.ofSeconds(20)).setBackoffCoefficient(2).setMaximumAttempts(5000).build();

	private final ActivityOptions activityOptions = ActivityOptions.newBuilder().setRetryOptions(retryoptions)
			.setStartToCloseTimeout(Duration.ofSeconds(10)).setScheduleToCloseTimeout(Duration.ofSeconds(5000)).build();

	private final PaymentsActivity activity = Workflow.newActivityStub(PaymentsActivity.class, activityOptions);

	@Override
	public void createPayment(Map<String, String> map) {
		this.status = activity.add(map);
		System.err.println("Current status :" + this.status);
		String amount = map.get("amt");

		boolean approved = false;

		while (!approved) {
			status = "ENTERED";

			// IA Approval only for > 50K
			if (Double.valueOf(amount) > 50000.0) {
				System.out.println("Sending request to IA service for approval");
				activity.sendForIAApproval(map);
				status = "IA_PENDING";
			} else {
				status = "IA_PASS";
			}

			// Wait for IA decision
			Workflow.await(
					() -> status.equals("IA_APPROVED") || status.equals("IA_PASS") || status.equals("SEND_BACK"));

			if (status.equals("SEND_BACK")) {
				activity.sendBack(map);
				System.out.println("Proposal sent back from IA for correction");

				continue; // go back ENTERED
			}

			// Approval stage
			status = "APPROVAL_PENDING";

			Workflow.await(() -> status.equals("APPROVED") || status.equals("SEND_BACK"));

			if (status.equals("SEND_BACK")) {

				activity.sendBack(map);

				System.out.println("Sent back by approver");

				continue; // restart ENTERED

			}

			if (status.equals("APPROVED")) {
				approved = true;
				activity.approve(map);
			}
		}

		Workflow.await(() -> status.equals("PAID"));
		activity.paid(map);
		System.out.println("Payment paid successfully");
	}

	@Override
	public void updateStatus(String status) {
		System.err.println("Signal received : " + status);
		this.status = status;

	}

	@Override
	public String getStatus() {
		return status;
	}

}
