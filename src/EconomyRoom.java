public class EconomyRoom extends Room{
    public EconomyRoom(int roomNumber, int maxPeople, boolean isBooked, Prices price) {
        super(roomNumber, maxPeople, price.getPrice(), isBooked);
    }

    public EconomyRoom(int roomNumber){
        super(roomNumber);
    }
}
