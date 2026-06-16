package erp.nextgen.accounts.nextgenAccounts.workflow;

import java.time.Duration;

import erp.nextgen.accounts.nextgenAccounts.activity.GreetingActivity;
import io.temporal.activity.ActivityOptions;
import io.temporal.workflow.Workflow;

public class GreetingWorkflowImpl implements GreetingWorkFlow {
	
	private final GreetingActivity activity = Workflow.newActivityStub(GreetingActivity.class,
			ActivityOptions.newBuilder()
			.setStartToCloseTimeout(Duration.ofSeconds(1))
			.build());
		
	@Override
	public String greet(String name) {
		return activity.sayHello(name);
	}

}
