package my.projects;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import java.util.Scanner;

@Configuration
@PropertySource("classpath:application.properties")
public class ApplicationConfiguration {

    @Bean
    public Scanner scanner() {
        return new Scanner(System.in);
    }

//    @Bean
//    public OperationConsoleListener operationConsoleListener(
//            Scanner scanner,
//            List<OperationCommandProcessor> commandProcessorList) {
//
//        Map<ConsoleOperationType, OperationCommandProcessor> map =
//                commandProcessorList
//                        .stream()
//                        .collect(
//                                Collectors.toMap(
//                                        OperationCommandProcessor::getOperationsType,
//                                        processor -> processor
//                                )
//                        );
//
//        return new OperationConsoleListener(scanner, map);
//    }

//    @Bean
//    public UserService userService(AccountService accountService) {
//        return new UserService(accountService);
//    }
//
//    @Bean
//    public AccountService accountService(
//            AccountProperties accountProperties
//    ) {
//        return new AccountService(accountProperties);
//    }
}
