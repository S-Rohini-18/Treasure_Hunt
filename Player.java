
import java.util.ArrayList;
import java.util.List;
public class Player {
    private String playerName;
    private Room currentRoom;
    private List<Item> inventory;
    // Constructor
    public Player(String playerName, Room startingRoom) {
        this.playerName = playerName;
        this.currentRoom = startingRoom;
        this.inventory = new ArrayList<>();
    }
    // Move player to another room
    public void moveTo(Room room) {
        currentRoom = room;
        System.out.println("You moved to " + room.getRoomName());
    }
    // Collect an item
    public void collectItem(Item item) {
        inventory.add(item);
        System.out.println("You collected: " + item.getItemName());
    }
    // Check whether player has the key
    public boolean hasKey() {
        for (Item item : inventory) {
            if (item.getItemType().equalsIgnoreCase("Key")) {
                return true;
            }
        }
        return false;
    }
    // Display inventory
    public void showInventory() {
        System.out.println("\n----- YOUR INVENTORY -----");
        if (inventory.isEmpty()) {
            System.out.println("Your inventory is empty.");
        } else {
            for (Item item : inventory) {
                System.out.println("- " + item.getItemName());
            }
        }
    }
    // Getters
    public String getPlayerName() {
        return playerName;
    }
    public Room getCurrentRoom() {
        return currentRoom;
    }
    public List<Item> getInventory() {
        return inventory;
    }
}
