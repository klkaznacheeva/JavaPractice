public class LuxRoom extends ProRoom{
    public LuxRoom(int roomNumber, int maxPeople, boolean isBooked, Prices price) {
        super(roomNumber, maxPeople, price.getPrice(), isBooked);
    }
}
