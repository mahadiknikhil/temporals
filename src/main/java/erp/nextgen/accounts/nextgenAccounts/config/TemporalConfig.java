package erp.nextgen.accounts.nextgenAccounts.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import erp.nextgen.accounts.nextgenAccounts.HelloWorkflowWorkflowImpl;
import erp.nextgen.accounts.nextgenAccounts.activity.GreetingActivityImpl;
import erp.nextgen.accounts.nextgenAccounts.activity.HelloWorldActivitiesImpl;
import erp.nextgen.accounts.nextgenAccounts.activity.PaymentsActivityImpl;
import erp.nextgen.accounts.nextgenAccounts.shared.Shared;
import erp.nextgen.accounts.nextgenAccounts.workflow.GreetingWorkFlow;
import erp.nextgen.accounts.nextgenAccounts.workflow.GreetingWorkflowImpl;
import erp.nextgen.accounts.nextgenAccounts.workflow.PaymentsWorkFLowImpl;
import io.temporal.client.WorkflowClient;
import io.temporal.serviceclient.WorkflowServiceStubs;
import io.temporal.worker.Worker;
import io.temporal.worker.WorkerFactory;

@Configuration
public class TemporalConfig {
	
	public static final String TASK_QUEUE = "greeting-task-queue";
	
	@Bean
	public WorkflowClient workflowClient() {
		WorkflowServiceStubs service = WorkflowServiceStubs.newLocalServiceStubs();
		return WorkflowClient.newInstance(service);
	}
	
	@Bean
	public WorkerFactory workerFatory(WorkflowClient client) {
		WorkerFactory factory = WorkerFactory.newInstance(client);
		Worker worker = factory.newWorker(Shared.PAYMENTS_TASK_QUEUE);
		worker.registerWorkflowImplementationTypes(PaymentsWorkFLowImpl.class);
		worker.registerActivitiesImplementations(new PaymentsActivityImpl());
		factory.start();
		return factory;
	}
	
	   @Bean
	    public WorkflowServiceStubs workflowServiceStubs() {
	        return WorkflowServiceStubs.newLocalServiceStubs();
	    }

}
