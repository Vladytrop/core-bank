package my.projects;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App
{
    public static void main( String[] args )
    {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("my.projects");

//        OperationConsoleListener consoleListener =  context.getBean(OperationConsoleListener.class);
//        consoleListener.start();
//        consoleListener.listenUpdates();
//        consoleListener.endListen();
    }
}
