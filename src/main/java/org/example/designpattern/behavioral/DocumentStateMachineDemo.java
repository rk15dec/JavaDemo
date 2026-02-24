package org.example.designpattern.behavioral;

/*✅ Example: Document Approval State Machine
	👇 States:
            Draft
            Submitted
            Approved
            Rejected

🧱 Pattern Structure
DocumentState → State interface
Concrete states: DraftState, SubmittedState, ApprovedState, RejectedState
DocumentContext → Context that holds the current state and triggers actions*/

interface DocumentState {
    void submit(DocumentContext context);
    void approve(DocumentContext context);
    void reject(DocumentContext context);
}

class DocumentContext{
    private DocumentState currentState;

    public DocumentContext(){
        this.currentState = new DraftState(); //Draft State
        System.out.println("Initial state: Draft");
    }

    public void setState(DocumentState currentState) {
        this.currentState = currentState;
    }

    public void submit(){
        currentState.submit(this);
    }

    public void approve(){
        currentState.approve(this);
    }

    public void reject(){
        currentState.reject(this);
    }
}

class DraftState implements DocumentState {

    @Override
    public void submit(DocumentContext context) {
        System.out.println("Document submitted for review.");
        context.setState(new SubmittedState());
    }

    @Override
    public void approve(DocumentContext context) {
        System.out.println("Draft cannot be approved directly.");
    }

    @Override
    public void reject(DocumentContext context) {
        System.out.println("Draft cannot be rejected.");
    }
}

class SubmittedState implements DocumentState{

    @Override
    public void submit(DocumentContext context) {
        System.out.println("Document already submitted.");
    }

    @Override
    public void approve(DocumentContext context) {
        System.out.println("Document approved.");
        context.setState(new ApprovedState());
    }

    @Override
    public void reject(DocumentContext context) {
        System.out.println("Document rejected.");
        context.setState(new RejectedState());
    }
}

class ApprovedState implements DocumentState {

    @Override
    public void submit(DocumentContext context) {
        System.out.println("Document already approved. No more submissions.");
    }

    @Override
    public void approve(DocumentContext context) {
        System.out.println("Document already approved.");
    }

    @Override
    public void reject(DocumentContext context) {
        System.out.println("Approved document cannot be rejected.");
    }
}


class RejectedState implements DocumentState {

    @Override
    public void submit(DocumentContext context) {
        System.out.println("Re-submitting the rejected document.");
        context.setState(new SubmittedState());
    }

    @Override
    public void approve(DocumentContext context) {
        System.out.println("Rejected document cannot be approved directly.");
    }

    @Override
    public void reject(DocumentContext context) {
        System.out.println("Document already rejected.");
    }
}

public class DocumentStateMachineDemo {
    public static void main(String[] args) {
        DocumentContext document = new DocumentContext();

        document.submit();   // Draft -> Submitted
        document.approve();  // Submitted -> Approved

        document.reject();   // Should not work (already approved)

        System.out.println("-----");

        // Rejected flow
        document = new DocumentContext();
        document.submit();   // Draft -> Submitted
        document.reject();   // Submitted -> Rejected
        document.submit();   // Rejected -> Submitted
    }
}
