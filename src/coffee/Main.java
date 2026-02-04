package coffee;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Client> clients = new ArrayList<>();
        int option;

        do {
            System.out.println("\n=== Coffee Clients ===");
            System.out.println("1. Add client");
            System.out.println("2. List clients");
            System.out.println("3. Update client");
            System.out.println("4. Delete client");
            System.out.println("5. Exit");

            option = sc.nextInt();
            sc.nextLine();

            switch (option){
                case 1 -> ClientService.addClient(clients, sc);
                case 2 -> ClientService.listClients(clients);
                case 3 -> ClientService.updateClient(clients, sc);
                case 4 -> ClientService.deleteClient(clients, sc);
                case 5 -> System.out.println("Bye bye...");
                default -> System.out.println("Invalid option...");
            }
        }while(option != 5);
    }
}
