package my.projects.operations.processors;

import my.projects.account.AccountService;
import my.projects.operations.ConsoleOperationType;
import my.projects.operations.OperationCommandProcessor;
import my.projects.user.UserService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class CreateAccountProcessor implements OperationCommandProcessor {

    private final Scanner scanner;
    private final UserService userService;
    private final AccountService accountService;

    public CreateAccountProcessor(Scanner scanner, UserService userService, AccountService accountService) {
        this.scanner = scanner;
        this.userService = userService;
        this.accountService = accountService;
    }

    @Override
    public void processOperation() {
        System.out.println("Enter the user id for which to create an account: ");
        int userId = Integer.parseInt(scanner.nextLine());
        var user = userService.findUserById(userId).orElseThrow(
                () -> new IllegalArgumentException("Not such user with id"
                        .formatted(userId)));
        var account = accountService.createAccount(user);

        user.getAccountsList().add(account);

        System.out.printf("New account created created with id:  %s for user: %s%n",
                account.getId(),
                user.getLogin());
    }

    @Override
    public ConsoleOperationType getOperationsType() {
        return ConsoleOperationType.ACCOUNT_CREATE;
    }
}
