package erp.nextgen.accounts.nextgenAccounts.workflow;

import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;

@WorkflowInterface
public interface GreetingWorkFlow {

	@WorkflowMethod
	String greet(String name);
}
