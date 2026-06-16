package erp.nextgen.accounts.nextgenAccounts.activity;

import java.util.Map;

import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;

@ActivityInterface
public interface PaymentsActivity {

	@ActivityMethod
	String add(Map<String, String> map);
	
	@ActivityMethod
    void sendForIAApproval(Map<String, String> map);
	
	void sendBack(Map<String,String> map);
	
	@ActivityMethod
	void approve(Map<String, String> map);
	
	@ActivityMethod
	void paid(Map<String, String> map);
}
