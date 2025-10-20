import java.util.Random;

public abstract class Room {
    protected  int roomNumber;
    protected  int maxPeople;
    protected  int pricePerNight;
    protected  boolean isBooked;

    public Room(int roomNumber, int maxPeople, int pricePerNight, boolean isBooked) {
        this.roomNumber = roomNumber;
        this.maxPeople = maxPeople;
        this.pricePerNight = pricePerNight;
        this.isBooked = isBooked;
    }

    public Room(int roomNumber) {
        Random random = new Random();
        this.roomNumber = roomNumber;
        this.maxPeople = random.nextInt(5) + 1;
        this.pricePerNight = 3000;
        this.isBooked = false;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public int getMaxPeople() {
        return maxPeople;
    }

    public void setMaxPeople(int maxPeople) {
        this.maxPeople = maxPeople;
    }

    public int getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(int pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void setBooked(boolean booked) {
        isBooked = booked;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " №" + roomNumber +
                " | Вместимость: " + maxPeople +
                " | Цена: " + pricePerNight + "₽/ночь" +
                " | Забронирована: " + (isBooked ? "Да" : "Нет");
    }
}
