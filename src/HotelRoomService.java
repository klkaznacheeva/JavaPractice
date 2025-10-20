public class HotelRoomService implements RoomService<Room>{
    @Override
    public void clean(Room room) {
        System.out.println("Комната №" + room.roomNumber + " убрана.");
    }

    @Override
    public void reserve(Room room) {
        if (room.isBooked) {
           throw new RoomAlreadyBookedException("Ошибка: комната №" + room.roomNumber + " уже забронирована.");
        } else {
            room.isBooked = true;
            System.out.println("Комната №" + room.roomNumber + " успешно забронирована.");
        }
    }

    @Override
    public void free(Room room) {
        if (!room.isBooked) {
            System.out.println("Комната №" + room.roomNumber + " уже свободна.");
        } else {
            room.isBooked = false;
            System.out.println("Комната №" + room.roomNumber + " освобождена.");
        }
    }
}
