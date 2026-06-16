package erp.nextgen.accounts.nextgenAccounts.activity;

import java.util.Map;

import erp.nextgen.accounts.nextgenAccounts.shared.Shared;
import erp.nextgen.accounts.nextgenAccounts.workflow.PaymentsWorkFlow;
import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;

public class PaymentsActivityImpl implements PaymentsActivity {

	@Override
	public String add(Map<String, String> map) {
		System.out.println("Payment Advice Added : " + map);
		return "ENTERED";
	}

	@Override
	public void sendForIAApproval(Map<String, String> map) {
		System.out.println("Send for IA Approval...");
	}

	@Override
	public void sendBack(Map<String, String> map) {
		System.out.println("Sent back for correction..."+map);

	}

	@Override
	public void approve(Map<String, String> map) {
		System.out.println("Payment approved successfully");

	}

	@Override
	public void paid(Map<String, String> map) {
		System.out.println("Payment Paid successfully");
	}

}
