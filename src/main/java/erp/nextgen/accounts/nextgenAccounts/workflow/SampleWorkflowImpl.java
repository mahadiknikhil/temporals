package erp.nextgen.accounts.nextgenAccounts.workflow;

import java.time.Duration;

import erp.nextgen.accounts.nextgenAccounts.activity.SampleActivities;
import io.temporal.activity.ActivityOptions;
import io.temporal.common.RetryOptions;
import io.temporal.workflow.Workflow;

public class SampleWorkflowImpl implements SampleWorkflow {
	
	private final RetryOptions retryOptions = RetryOptions.newBuilder()
	        .setInitialInterval(Duration.ofSeconds(2))  // First retry will occur 2 seconds
	        .setBackoffCoefficient(2.0)                 // Double the dealy after each retry
	        .setMaximumInterval(Duration.ofSeconds(5))  // Up to maximum dealy of 5 seconds
	        .setMaximumAttempts(3)                      // Fail the activity after 3 attempts
	        .build();

	private final ActivityOptions options = ActivityOptions.newBuilder()
	        .setStartToCloseTimeout(Duration.ofSeconds(50))
	        //.setHeartbeatTimeout(Duration.ofSeconds(3))
	        .setRetryOptions(retryOptions)
	        .build();
	
	private SampleActivities activities = Workflow.newActivityStub(SampleActivities.class,options);

	@Override
	public String execute(int id) {
		
		activities.sampleActivity(id);
		
		Workflow.sleep(Duration.ofSeconds(5));
		activities.sampleActivit2(id);
		
		activities.sampleActivit3(id);
		
		return "success";
	}

}
