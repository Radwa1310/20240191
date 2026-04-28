// MVCPatternDemo.java (Main)
public class Main {

    public static void main(String[] args) {


        Employee model = new Employee(
                101,
                "Radwa",
                "radwa@gmail.com"
        );


        EmployeeView view = new EmployeeView();


        EmployeeController controller =
                new EmployeeController(model, view);


        controller.updateView();

        System.out.println("\nAfter Update:\n");


        controller.setEmployeeName("Dodo");
        controller.setEmployeeEmail("dodo@gmail.com");
        controller.setEmployeeId(202);


        controller.updateView();
    }
}