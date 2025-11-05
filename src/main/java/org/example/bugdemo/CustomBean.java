package org.example.bugdemo;

import lombok.AllArgsConstructor;
import org.flowable.engine.delegate.BpmnError;
import org.flowable.engine.runtime.Execution;


@AllArgsConstructor
public class CustomBean {

    //We are intentionally not extending JavaDelegate and using a plain 'ole Spring Bean because our custom logic
    // contains quite a few methods related to specific business tasks, and a refactor would be extensive
    // and a last-resort effort.
    public String testBpmnError(Execution execution, Boolean throwError) {
        if(throwError) {
            //I want to catch this in my error boundary event and do things with it - not stop my process.
            throw new BpmnError("testErrorCode", "test error message");
        } else {
            return "some test text";
        }
    }
}
