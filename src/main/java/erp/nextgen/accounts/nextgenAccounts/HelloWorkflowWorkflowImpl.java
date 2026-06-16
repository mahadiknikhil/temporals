package erp.nextgen.accounts.nextgenAccounts;

import java.time.Duration;

import erp.nextgen.accounts.nextgenAccounts.activity.HelloWorldActivities;
import io.temporal.activity.ActivityOptions;
import io.temporal.workflow.Workflow;

public class HelloWorkflowWorkflowImpl implements HelloWorkflowWorkflow {

	ActivityOptions options = ActivityOptions.newBuilder()
            .setStartToCloseTimeout(Duration.ofSeconds(60))
            .build();
	
	private final HelloWorldActivities activity = Workflow.newActivityStub(HelloWorldActivities.class, options);
	
	@Override
	public String greetSomeone(String name) {
		 return "Hello " + name + "!";
	}

}
