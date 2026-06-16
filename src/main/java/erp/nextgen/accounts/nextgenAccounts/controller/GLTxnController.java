package erp.nextgen.accounts.nextgenAccounts.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import erp.nextgen.accounts.nextgenAccounts.HelloWorkflowWorkflow;
import erp.nextgen.accounts.nextgenAccounts.HelloWorkflowWorkflowImpl;
import erp.nextgen.accounts.nextgenAccounts.config.TemporalConfig;
import erp.nextgen.accounts.nextgenAccounts.shared.Shared;
import erp.nextgen.accounts.nextgenAccounts.workflow.GreetingWorkFlow;
import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;
import io.temporal.serviceclient.WorkflowServiceStubs;
import io.temporal.worker.Worker;
import io.temporal.worker.WorkerFactory;

@RestController
@RequestMapping("/gl-txn")
public class GLTxnController {
	
	private final WorkflowClient workflowClient;

	public GLTxnController(WorkflowClient workflowClient) {
		this.workflowClient = workflowClient;
	}

	@GetMapping("/hello")
	public ResponseEntity<String> getHello() {
		return new ResponseEntity<>("Hello", HttpStatus.OK);
	}

	@PostMapping("/add")
	public ResponseEntity<String> add() throws InterruptedException {
		Thread.sleep(2000);
		return new ResponseEntity<>("GL Transaction added successfully with GL txn no 2026000001", HttpStatus.OK);
	}

	@GetMapping("/view")
	public ResponseEntity<Map<String, String>> view() {
		Map<String, String> map = new HashMap<>();
		map.put("gLTxnNo", "2026000001");
		map.put("gLTxnType", "JV");
		map.put("logicalLocCode", "MUMBAI");
		map.put("txnAmt", "10000");
		map.put("txnDate", "2026-06-04");
		return new ResponseEntity<>(map, HttpStatus.OK);
	}

	@GetMapping("/hello-world/{name}")
	public String getHelloWorld(@PathVariable String name) {
		HelloWorkflowWorkflow workflow = workflowClient.newWorkflowStub(
				HelloWorkflowWorkflow.class,
				WorkflowOptions.newBuilder()
				 .setTaskQueue(
                         Shared.HELLO_WORLD_TASK_QUEUE)
                 .build());
		
		return workflow.greetSomeone(name);
	}
}
