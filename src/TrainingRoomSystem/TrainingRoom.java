package TrainingRoomSystem;

public class TrainingRoom {
    private String roomCode;
    private int capacity;
    private int bookedSeats;

    public TrainingRoom(String roomCode,int capacity){
        this.roomCode=roomCode;
        this.capacity=capacity;
        this.bookedSeats=0;
    }

    public TrainingRoom(String roomCode, int capacity, int bookedSeats) {
        this.roomCode = roomCode;
        this.capacity = capacity;
        if (bookedSeats >= 0 && bookedSeats <= capacity) {
            this.bookedSeats = bookedSeats;
        } else {
            this.bookedSeats = 0;
        }
    }

    public String getRoomCode() {
        return roomCode;
    }

    public void setRoomCode(String roomCode) {
        this.roomCode = roomCode;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getBookedSeats() {
        return bookedSeats;
    }

    public void setBookedSeats(int bookedSeats) {
        this.bookedSeats = bookedSeats;
    }

    public boolean bookSeats(){
        if (bookedSeats < capacity) {
            bookedSeats++;
            return true;
        }
        return false;
    }

    public boolean bookSeats(int count) {
        if (count > 0 && count <= getAvailableSeats()) {
            bookedSeats += count;
            return true;
        }
        return false;
    }

    public int getAvailableSeats() {
        return capacity - bookedSeats;
    }

    public void printInfo() {
        System.out.println("Room: " + roomCode
                + " | Capacity: " + capacity
                + " | Booked: " + bookedSeats
                + " | Available: " + getAvailableSeats());
    }
}
