
import java.util.ArrayList;
import java.util.List;
public class Room {
    private int roomId;
    private String roomName;
    private boolean isLocked;
    private List<Item> items;
    private List<Room> connectedRooms;
    // Constructor
    public Room(int roomId, String roomName, boolean isLocked) {
        this.roomId = roomId;
        this.roomName = roomName;
        this.isLocked = isLocked;
        items = new ArrayList<>();
        connectedRooms = new ArrayList<>();
    }
    // Add item to room
    public void addItem(Item item) {
        items.add(item);
    }
    // Remove item from room
    public void removeItem(Item item) {
        items.remove(item);
    }
    // Connect two rooms
    public void connectRoom(Room room) {
        connectedRooms.add(room);
    }
    // Unlock room
    public void unlockRoom() {
        isLocked = false;
        System.out.println(roomName + " is now unlocked!");
    }
    // Display room details
    public void displayRoom() {
        System.out.println("\nRoom: " + roomName);
        if (isLocked) {
            System.out.println("Status: Locked");
        } else {
            System.out.println("Status: Open");
        }
        System.out.println("Available items:");

        for (Item item : items) {
            System.out.println("- " + item.getItemName());
        }
    }
    // Getters
    public int getRoomId() {
        return roomId;
    }
    public String getRoomName() {
        return roomName;
    }
    public boolean isLocked() {
        return isLocked;
    }
    public List<Item> getItems() {
        return items;
    }
    public List<Room> getConnectedRooms() {
        return connectedRooms;
    }
}
