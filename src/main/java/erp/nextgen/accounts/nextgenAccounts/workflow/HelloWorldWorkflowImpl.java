package erp.nextgen.accounts.nextgenAccounts.workflow;

import java.time.Duration;

import erp.nextgen.accounts.nextgenAccounts.activity.HelloWorldActivities;
import io.temporal.activity.ActivityOptions;
import io.temporal.workflow.Workflow;

public class HelloWorldWorkflowImpl implements HelloWorldWorkflow {

	 ActivityOptions options = ActivityOptions.newBuilder()
	            .setStartToCloseTimeout(Duration.ofSeconds(60))
	            .build();
	
	 private final HelloWorldActivities activity = Workflow.newActivityStub(HelloWorldActivities.class, options);
	
	@Override
	public String greeting(String name) {
		return activity.composeGreeting(name);
	}

}
