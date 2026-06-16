package erp.nextgen.accounts.nextgenAccounts.controller;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import erp.nextgen.accounts.nextgenAccounts.config.TemporalConfig;
import erp.nextgen.accounts.nextgenAccounts.shared.Shared;
import erp.nextgen.accounts.nextgenAccounts.workflow.GreetingWorkFlow;
import erp.nextgen.accounts.nextgenAccounts.workflow.PaymentsWorkFlow;
import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;

@RestController
@RequestMapping("/payment-advice")
public class PaymentAdviceController {

	private static final String PAYMENT_WORKFLOW_ID = "payment-00005";

	private final WorkflowClient workflowClient;

	public PaymentAdviceController(WorkflowClient workflowClient) {
		this.workflowClient = workflowClient;
	}

	private final ExecutorService executor = Executors.newFixedThreadPool(200);

	@GetMapping("/add")
	public ResponseEntity<String> add() throws InterruptedException {

		Integer amount = 2026000000;

		for (int i = 0; i <= 1000; i++) {
			executor.submit(() -> {
				PaymentsWorkFlow workFlow = workflowClient.newWorkflowStub(PaymentsWorkFlow.class,
						WorkflowOptions.newBuilder().setWorkflowId("PAY-" + UUID.randomUUID())
								.setTaskQueue(Shared.PAYMENTS_TASK_QUEUE).build());
				Map<String, String> map = Map.of("pymtAdviceNo", String.valueOf(amount + 1), "amt", "100000.00",
						"partyCode", "emp", "partyName", "Abc", "AcctNo", "123456543234");

				WorkflowClient.start(() -> workFlow.createPayment(map));
			});
			System.out.println("Workflow started : " + i);
		}
		
		executor.shutdown();

		return new ResponseEntity<>("Payment advice added successfully with Payment advice no 2026000001",
				HttpStatus.OK);
	}

	@GetMapping("/ia-aprv")
	public ResponseEntity<String> iaApproval() {
		PaymentsWorkFlow workflow = workflowClient.newWorkflowStub(PaymentsWorkFlow.class, PAYMENT_WORKFLOW_ID);
		workflow.updateStatus("IA_APPROVED");
		return new ResponseEntity<>("IA_APPROVED", HttpStatus.OK);
	}

	@GetMapping("/sent-back")
	public ResponseEntity<String> sentBack() {
		PaymentsWorkFlow workflow = workflowClient.newWorkflowStub(PaymentsWorkFlow.class, PAYMENT_WORKFLOW_ID);
		workflow.updateStatus("SEND_BACK");
		return new ResponseEntity<>("SEND_BACK", HttpStatus.OK);
	}

	@GetMapping("/status-aprv")
	public ResponseEntity<String> aprv() {
		PaymentsWorkFlow workflow = workflowClient.newWorkflowStub(PaymentsWorkFlow.class, PAYMENT_WORKFLOW_ID);
		workflow.updateStatus("APPROVED");
		return new ResponseEntity<>("APPROVED", HttpStatus.OK);
	}

	@GetMapping("/status-paid")
	public ResponseEntity<String> paid() {
		PaymentsWorkFlow workflow = workflowClient.newWorkflowStub(PaymentsWorkFlow.class, PAYMENT_WORKFLOW_ID);
		workflow.updateStatus("PAID");
		return new ResponseEntity<>("PAID", HttpStatus.OK);
	}

	@GetMapping("/status")
	public ResponseEntity<String> getStatus() {
		PaymentsWorkFlow workflow = workflowClient.newWorkflowStub(PaymentsWorkFlow.class, PAYMENT_WORKFLOW_ID);
		return new ResponseEntity<>(workflow.getStatus(), HttpStatus.OK);
	}

	@GetMapping("/hello/{name}")
	public String hello(@PathVariable String name) {
		GreetingWorkFlow workFlow = workflowClient.newWorkflowStub(GreetingWorkFlow.class,
				WorkflowOptions.newBuilder().setTaskQueue(TemporalConfig.TASK_QUEUE).build());

		return workFlow.greet(name);
	}
}
