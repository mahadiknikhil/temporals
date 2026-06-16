package erp.nextgen.accounts.nextgenAccounts.activity;

public class GreetingActivityImpl implements GreetingActivity {

	@Override
	public String sayHello(String name) {
		return "Hello " + name + " from Temporal Activity";
	}

}
