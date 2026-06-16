package erp.nextgen.accounts.nextgenAccounts.workflow;

import java.util.Map;

import io.temporal.workflow.QueryMethod;
import io.temporal.workflow.SignalMethod;
import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;

@WorkflowInterface
public interface PaymentsWorkFlow {

	@WorkflowMethod
	void createPayment(Map<String, String> map);

	@SignalMethod
	void updateStatus(String status);
	
	 @QueryMethod
	 String getStatus();
}
