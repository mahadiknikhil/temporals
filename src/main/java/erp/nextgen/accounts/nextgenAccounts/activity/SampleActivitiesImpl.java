package erp.nextgen.accounts.nextgenAccounts.activity;

import org.springframework.web.client.RestClient;

public class SampleActivitiesImpl implements SampleActivities{
	
	
	private RestClient restClient = RestClient.create();
	
	@Override
	public void sampleActivity(int id) {
		
//		String data = restClient.get()
//		        .uri("https://jsonplaceholder.typicode.com/posts/1")
//		        .retrieve()
//		        .body(String.class);
		System.out.println("[Data from remote service]");
		
	}
	
	@Override
	public void sampleActivit2(int id) {
		
//		String data = restClient.get()
//		        .uri("https://jsonplaceholder.typicode.com/posts/1")
//		        .retrieve()
//		        .body(String.class);
		System.out.println("[Data from remote service]");
		
	}
	
	@Override
	public void sampleActivit3(int id) {
		
//		String data = restClient.get()
//		        .uri("https://jsonplaceholder.typicode.com/posts/1")
//		        .retrieve()
//		        .body(String.class);
		System.out.println("[Data from remote service]");
	
		
	}

}
