package employee;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        Employeeservice service = context.getBean(Employeeservice.class);

        service.addEmployee(new Employee(1, "Ravi", 50000));
        service.addEmployee(new Employee(2, "Anita", 60000));

        service.listEmployees().forEach(System.out::println);

        context.close();
    }
}
