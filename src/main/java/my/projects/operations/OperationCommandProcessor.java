package my.projects.operations;

public interface OperationCommandProcessor {

    void processOperation();

    ConsoleOperationType getOperationsType();
}
