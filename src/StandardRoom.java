public class StandardRoom extends ProRoom {
    public StandardRoom(int roomNumber, int maxPeople, boolean isBooked, Prices price) {
        super(roomNumber, maxPeople, price.getPrice(), isBooked);
    }
}
