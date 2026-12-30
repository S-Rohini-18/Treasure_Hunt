
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Game {

    private Player player;
    private List<Room> rooms;
    private Scanner scanner;

    // Constructor
    public Game() {
        rooms = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    // Start the game
    public void startGame() {

        displayInstructions();

        System.out.print("\nEnter your name: ");
        String name = scanner.nextLine();

        createRooms(name);

        System.out.println("\nWelcome " + player.getPlayerName() + "!");
        System.out.println("Your treasure hunt begins now!");

        // Main game loop
        while (true) {

            player.getCurrentRoom().displayRoom();

            checkForItems();

            if (checkWinCondition()) {
                endGame();
                break;
            }

            System.out.println("\nWhat would you like to do?");
            System.out.println("1. Move to another room");
            System.out.println("2. View inventory");
            System.out.println("3. Exit game");

            System.out.print("Enter choice: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    processPlayerMove();
                    break;

                case "2":
                    player.showInventory();
                    break;

                case "3":
                    System.out.println("Thanks for playing!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Display instructions
    public void displayInstructions() {

        System.out.println("=================================");
        System.out.println("       TREASURE HUNT GAME");
        System.out.println("=================================");

        System.out.println("\nInstructions:");
        System.out.println("1. Explore the five connected rooms.");
        System.out.println("2. Collect useful items.");
        System.out.println("3. Find the key to unlock the treasure room.");
        System.out.println("4. Find the hidden treasure to win!");
    }

    // Create rooms and player
    public void createRooms(String playerName) {

        Room room1 = new Room(1, "Entrance", false);
        Room room2 = new Room(2, "Library", false);
        Room room3 = new Room(3, "Storage Room", false);
        Room room4 = new Room(4, "Mystery Room", false);
        Room room5 = new Room(5, "Treasure Room", true);

        // Connect rooms
        connectRooms(room1, room2);
        connectRooms(room1, room3);
        connectRooms(room2, room4);
        connectRooms(room3, room4);
        connectRooms(room4, room5);

        // Place items
        room1.addItem(new Item("Gold Coin", "Collectible"));
        room2.addItem(new Item("Treasure Map", "Collectible"));
        room3.addItem(new Item("Golden Key", "Key"));
        room4.addItem(new Item("Magic Stone", "Collectible"));
        room5.addItem(new Item("Diamond Treasure", "Treasure"));

        // Store rooms
        rooms.add(room1);
        rooms.add(room2);
        rooms.add(room3);
        rooms.add(room4);
        rooms.add(room5);

        // Create player
        player = new Player(playerName, room1);
    }

    // Connect rooms in both directions
    public void connectRooms(Room room1, Room room2) {

        room1.connectRoom(room2);
        room2.connectRoom(room1);
    }

    // Display available rooms
    public void displayAvailableRooms() {

        List<Room> connectedRooms =
                player.getCurrentRoom().getConnectedRooms();

        System.out.println("\nAvailable rooms:");

        for (int i = 0; i < connectedRooms.size(); i++) {

            Room room = connectedRooms.get(i);

            System.out.println(
                (i + 1) + ". " + room.getRoomName()
                + (room.isLocked() ? " [LOCKED]" : "")
            );
        }
    }

    // Handle player movement
    public void processPlayerMove() {

        displayAvailableRooms();

        List<Room> connectedRooms =
                player.getCurrentRoom().getConnectedRooms();

        System.out.print("\nChoose a room: ");

        try {

            int choice = Integer.parseInt(scanner.nextLine());

            if (choice < 1 || choice > connectedRooms.size()) {

                System.out.println("Invalid room selection!");
                return;
            }

            Room selectedRoom = connectedRooms.get(choice - 1);

            // Check locked room
            if (selectedRoom.isLocked()) {

                if (player.hasKey()) {

                    System.out.println("You have the key!");
                    selectedRoom.unlockRoom();

                } else {

                    System.out.println("This room is locked!");
                    System.out.println("Find the key first.");
                    return;
                }
            }

            player.moveTo(selectedRoom);

        } catch (NumberFormatException e) {

            System.out.println("Please enter a valid number!");
        }
    }

    // Check and collect items
    public void checkForItems() {

        List<Item> items = player.getCurrentRoom().getItems();

        if (items.isEmpty()) {
            return;
        }

        System.out.println("\nItems found in this room:");

        for (Item item : items) {

            System.out.println("- " + item.getItemName());
        }

        System.out.print("Do you want to collect these items? (yes/no): ");

        String answer = scanner.nextLine();

        if (answer.equalsIgnoreCase("yes")) {

            // Copy list to avoid modifying it during iteration
            List<Item> collectedItems = new ArrayList<>(items);

            for (Item item : collectedItems) {

                player.collectItem(item);
                player.getCurrentRoom().removeItem(item);
            }

        } else {

            System.out.println("Items left in the room.");
        }
    }

    // Check winning condition
    public boolean checkWinCondition() {

        for (Item item : player.getInventory()) {

            if (item.getItemType().equalsIgnoreCase("Treasure")) {
                return true;
            }
        }

        return false;
    }

    // End game
    public void endGame() {

        System.out.println("\n=================================");
        System.out.println("       TREASURE FOUND!");
        System.out.println("=================================");

        System.out.println("Congratulations, "
                + player.getPlayerName() + "!");

        System.out.println("You won the Treasure Hunt!");

        player.showInventory();
    }
}
