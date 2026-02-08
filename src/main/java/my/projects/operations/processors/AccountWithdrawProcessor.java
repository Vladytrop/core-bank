package my.projects.operations.processors;

import my.projects.account.AccountService;
import my.projects.operations.ConsoleOperationType;
import my.projects.operations.OperationCommandProcessor;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class AccountWithdrawProcessor implements OperationCommandProcessor {

    private final Scanner scanner;
    private final AccountService accountService;

    public AccountWithdrawProcessor(Scanner scanner, AccountService accountService) {
        this.scanner = scanner;
        this.accountService = accountService;
    }

    @Override
    public void processOperation() {
        System.out.println("Enter account id: ");
        int accountId = Integer.parseInt(scanner.nextLine());
        System.out.println("Enter amount to withdraw: ");
        int amountToWithdraw = Integer.parseInt(scanner.nextLine());
        accountService.withdrawFromAccount(accountId, amountToWithdraw);
        System.out.printf("Successfully withdraw amount: %s to account id: %s", amountToWithdraw, accountId);
    }

    @Override
    public ConsoleOperationType getOperationsType() {
        return ConsoleOperationType.ACCOUNT_WITHDRAW;
    }
}
