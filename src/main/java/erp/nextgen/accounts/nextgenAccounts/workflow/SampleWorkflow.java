package erp.nextgen.accounts.nextgenAccounts.workflow;

import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;

@WorkflowInterface
public interface SampleWorkflow {
	
	@WorkflowMethod
	public String execute(int id);
	
	//public String getStatus;
}
