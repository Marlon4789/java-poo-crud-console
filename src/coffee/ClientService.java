package coffee;

import java.util.ArrayList;
import java.util.Scanner;

public class ClientService {

    // ADD
    public  static void addClient(ArrayList<Client> clients, Scanner sc){
        try {
            System.out.println("Add Name: ");
            String name = sc.nextLine();

            System.out.println("Add Email: ");
            String email = sc.nextLine();

            System.out.println("Add Points: ");
            int points = sc.nextInt();

            clients.add(new Client(name, email, points));
            System.out.println("Client added successfully");
        }catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    // READ
    public static void listClients(ArrayList<Client> clients){
        if (clients.isEmpty()){
            System.out.println("No clients registered");
            return;
        }
        for (int i=0; i < clients.size(); i++){
            Client c = clients.get(i);
            System.out.println(
                    i + " | " +
                            c.getName() + " | " +
                            c.getEmail() + " | " +
                            c.getPoints()
            );
        }
    }

    // UPDATE
    public static void updateClient(ArrayList<Client> clients, Scanner sc){
        if (clients.isEmpty()){
            System.out.println("No clients to update");
            return;
        }

        listClients(clients); // list clients

        System.out.println("Search by email: ");
        String searchEmail = sc.nextLine();

        Client found = null;

        for (Client c : clients){
            if (c.getEmail().equalsIgnoreCase(searchEmail)){
                found = c;
                break;
            }
        }

        if (found == null){
            System.out.println("Email not found");
            return;
        }

        System.out.println("1. Change name");
        System.out.println("2. Change email");
        System.out.println("3. Add points");

        int option = sc.nextInt();
        sc.nextLine();

        switch (option){
            case 1:
                System.out.println("New name: ");
                found.changeName(sc.nextLine());
                break;
            case 2:
                System.out.println("New email: ");
                found.changeEmail(sc.nextLine());
                break;
            case 3:
                System.out.println("Points to add: ");
                found.addPoints(sc.nextInt());
                break;
            default:
                System.out.println("Invalid option");
                break;
        }
        System.out.println("Client updated");
    }

    // DELETE
    public static void deleteClient(ArrayList<Client> clients, Scanner sc){
        if (clients.isEmpty()){
            System.out.println("No clients to delete...");
            return;
        }

        System.out.println("Email to delete: ");
        String email = sc.nextLine();

        Client toDelete = null;

        for (Client c : clients){
            if (c.getEmail().equalsIgnoreCase(email)){
                toDelete = c;
                break;
            }
        }

        if (toDelete == null){
            System.out.println("Client not found...");
            return;
        }

        clients.remove(toDelete);
        System.out.println("Client deleted successfully...");
    }
}
