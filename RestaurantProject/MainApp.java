import javax.swing.*;
import java.io.FileWriter;
import java.io.IOException;


// Interface 1
interface Orderable {
    double getItemPrice(int choice);
}

//  Interface 2 
interface Reservable {
    boolean validHour(int hour);
}

//  Parent Class 
class Business {
    protected String name;

    public Business(String name) {
        this.name = name;
    }
}

//  Child Class 
class Restaurant extends Business implements Orderable, Reservable {

    private String[] items = {"Pizza", "Burger", "Salad"};
    private double[] prices = {10.99, 7.99, 5.99};

    public Restaurant() {
        super("Simple Restaurant");
    }

    public String getItem(int index) {
        return items[index];
    }

    public double getItemPrice(int choice) {
        return prices[choice];
    }

    public boolean validHour(int hour) {
        return hour >= 9 && hour <= 21;
    }
}

//  Main Class 
public class MainApp {

    public static void main(String[] args) {

        Restaurant restaurant = new Restaurant();

        // The customer information
        String customerName = JOptionPane.showInputDialog("Enter your name:");
        String contact = JOptionPane.showInputDialog("Enter phone or email:");

        // Order type selection (SWITCH STATEMENT)
        int orderType = Integer.parseInt(
                JOptionPane.showInputDialog(
                        "Select Service Type:\n1. Reservation\n2. Pickup Order\n3. Delivery Order\nEnter 1–3:"
                )
        );

        String summary =
                "Restaurant: " + restaurant.name +
                "\nCustomer: " + customerName +
                "\nContact: " + contact + "\n";

        //  RESERVATION 
        if (orderType == 1) {

            String date = JOptionPane.showInputDialog("Enter reservation date (MM/DD):");
            int hour;
            boolean valid;

            do {
                hour = Integer.parseInt(
                        JOptionPane.showInputDialog("Enter reservation hour (9–21):")
                );

                if (restaurant.validHour(hour)) {
                    valid = true;
                } else {
                    JOptionPane.showMessageDialog(
                            null,
                            "Invalid time. Restaurant hours are 9 AM to 9 PM."
                    );
                    valid = false;
                }
            } while (!valid);

            summary += "\nService Type: Reservation" +
                       "\nDate: " + date +
                       "\nTime: " + hour + ":00" +
                       "\n\nReservation confirmed.";

        }
        // PICKUP or DELIVERY
        else if (orderType == 2 || orderType == 3) {

            String address = "";

            if (orderType == 3) {
                address = JOptionPane.showInputDialog("Enter delivery address:");
            }

            double totalPrice = 0;
            String orderItems = "";
            int addMore;

            // Menu loop (MULTIPLE ITEMS)
            do {
                int choice = Integer.parseInt(
                        JOptionPane.showInputDialog(
                                "Menu:\n1. Pizza - $10.99\n2. Burger - $7.99\n3. Salad - $5.99\nSelect item (1-3):"
                        )
                ) - 1;

                String item = restaurant.getItem(choice);
                double price = restaurant.getItemPrice(choice);

                orderItems += item + " - $" + price + "\n";
                totalPrice += price;

                addMore = JOptionPane.showConfirmDialog(
                        null,
                        "Add another item?",
                        "Menu",
                        JOptionPane.YES_NO_OPTION
                );

            } while (addMore == JOptionPane.YES_OPTION);

            summary += "\nService Type: " +
                       (orderType == 2 ? "Pickup" : "Delivery");

            if (orderType == 3) {
                summary += "\nDelivery Address: " + address;
            }

            summary += "\n\nItems Ordered:\n" + orderItems +
                       "\nTotal Price: $" + totalPrice;
        }
        // INVALID OPTION 
        else {
            JOptionPane.showMessageDialog(null, "Invalid selection. Program ending.");
            System.exit(0);
        }

        // Display summary
        JOptionPane.showMessageDialog(null, summary);

        // Save to file
        try {
            FileWriter writer = new FileWriter("OrderSummary.txt");
            writer.write(summary);
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        JOptionPane.showMessageDialog(null, "Information saved successfully.");
    }
}
