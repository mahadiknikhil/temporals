package erp.nextgen.accounts.nextgenAccounts.activity;

import io.temporal.activity.ActivityInterface;

@ActivityInterface
public interface HelloWorldActivities {

	String composeGreeting(String name);

}
