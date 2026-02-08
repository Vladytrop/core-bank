package my.projects.operations.processors;

import my.projects.operations.ConsoleOperationType;
import my.projects.operations.OperationCommandProcessor;
import my.projects.user.User;
import my.projects.user.UserService;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ShowAllUsersProcessor implements OperationCommandProcessor {

    private final UserService userService;

    public ShowAllUsersProcessor(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void processOperation() {
        List<User> users = userService.getAllUsers();
        System.out.println("List of all users: ");
        users.forEach(System.out::println);
    }

    @Override
    public ConsoleOperationType getOperationsType() {
        return ConsoleOperationType.SHOW_ALL_USERS;
    }
}
