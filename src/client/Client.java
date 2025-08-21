package client;

import app.controller.CarController;
import app.controller.ParkingSpotController;
import app.controller.PaymentController;
import app.controller.TicketController;
import app.model.Car;
import app.model.ParkingSpot;
import app.model.Payment;
import app.model.Ticket;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;

public class Client {
    public static void main(String[] args) {
        AbstractApplicationContext context=new AnnotationConfigApplicationContext("app");
        CarController controller = context.getBean(CarController.class);
        ParkingSpotController parkController = context.getBean(ParkingSpotController.class);
        PaymentController payController = context.getBean(PaymentController.class);
        TicketController ticketController=context.getBean(TicketController.class);

        Car car= controller.getById(1L);
        ParkingSpot parkingSpot = parkController.getById(1000L);
        Payment payment= payController.getById(3L);
        Ticket ticket= ticketController.getById(1L);

        System.out.println(car);
        System.out.println(parkingSpot);
        System.out.println(payment);
        System.out.println(ticket);
    }
}
