package erp.nextgen.accounts.nextgenAccounts.config;

import org.springframework.context.annotation.Configuration;

import erp.nextgen.accounts.nextgenAccounts.HelloWorkflowWorkflowImpl;
import erp.nextgen.accounts.nextgenAccounts.activity.HelloWorldActivitiesImpl;
import erp.nextgen.accounts.nextgenAccounts.activity.PaymentsActivityImpl;
import erp.nextgen.accounts.nextgenAccounts.activity.SampleActivitiesImpl;
import erp.nextgen.accounts.nextgenAccounts.shared.Shared;
import erp.nextgen.accounts.nextgenAccounts.workflow.PaymentsWorkFLowImpl;
import erp.nextgen.accounts.nextgenAccounts.workflow.SampleWorkflowImpl;
import io.temporal.client.WorkflowClient;
import io.temporal.serviceclient.WorkflowServiceStubs;
import io.temporal.worker.Worker;
import io.temporal.worker.WorkerFactory;
import jakarta.annotation.PostConstruct;

@Configuration
public class WorkerConfig {
    public static final String taskQueueName = "accounts-worker-queue";

    private final WorkflowServiceStubs serviceStubs;
    public WorkerConfig(WorkflowServiceStubs serviceStubs) {
        this.serviceStubs = serviceStubs;
    }
    @PostConstruct
    public void startWorker() {
        WorkflowClient client = WorkflowClient.newInstance(serviceStubs);
        WorkerFactory factory = WorkerFactory.newInstance(client);
        Worker worker = factory.newWorker(Shared.PAYMENTS_TASK_QUEUE);
        worker.registerWorkflowImplementationTypes(PaymentsWorkFLowImpl.class);
        worker.registerActivitiesImplementations(new PaymentsActivityImpl());
        factory.start();
    }
}
 