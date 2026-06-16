package erp.nextgen.accounts.nextgenAccounts.activity;

import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;

@ActivityInterface
public interface GreetingActivity {

	@ActivityMethod
	String sayHello(String name);
}
