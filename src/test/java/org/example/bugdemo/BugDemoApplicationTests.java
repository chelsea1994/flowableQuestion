package org.example.bugdemo;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.flowable.engine.HistoryService;
import org.flowable.engine.ManagementService;
import org.flowable.engine.ProcessEngine;
import org.flowable.engine.RepositoryService;
import org.flowable.engine.RuntimeService;
import org.flowable.engine.TaskService;
import org.flowable.engine.impl.persistence.entity.ExecutionEntityImpl;
import org.flowable.engine.runtime.ProcessInstance;
import org.flowable.engine.test.Deployment;
import org.flowable.task.api.Task;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.flowable.spring.impl.test.FlowableSpringExtension;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ExtendWith(FlowableSpringExtension.class)
@ExtendWith(SpringExtension.class)
@ExtendWith(MockitoExtension.class)
@ContextConfiguration(classes = TestConfiguration.class)
class BugDemoApplicationTests {

	public static final String TENANT = "tenant1";

	@Autowired
	protected ProcessEngine processEngine;

	@Autowired
	protected RuntimeService runtimeService;

	@Autowired
	protected HistoryService historyService;

	@Autowired
	protected TaskService taskService;

	@Autowired
	protected RepositoryService repositoryService;

	@Autowired
	protected ManagementService managementService;

	private final Map<String, Object> input = new HashMap<>();

	/*
	I had to run "mvn clean test" to get the unit test working.

	To see a text doc of the result I get when I run this test, see myResult.txt. Line 73 and 59 show my thrown
	BpmnError is the cause, but the FlowableException is what bubbles up - from docs and forums, my understanding is that
	FlowableExceptions can't be caught in boundary events, but I have also read that throwing a BpmnError from custom java
	logic and catching that BpmnError is the ideal error handling method. Docs also mainly show examples of JavaDelegates,
	and I am wondering if using a plain ole spring bean is why I'm seeing issues.
	*/

	@Test
	@Deployment(tenantId = TENANT, resources = {
			"processes/rootProcess.bpmn20.xml",
			"processes/callActivity.bpmn20.xml",
	})
	public void testProcess() {
		input.put("myKey", "myValue");
		final ProcessInstance proc = runtimeService.startProcessInstanceByKeyAndTenantId(
				"mySimpleProcess", input, TENANT);

		//we don't get past this point, I didn't bother with further assertions etc.

		/*final String procId = proc.getProcessInstanceId();
		List<ExecutionEntityImpl> executions = ((ExecutionEntityImpl) proc).getExecutions();
		Task task = taskService.createTaskQuery().singleResult();*/
	}



}
