public class LuxService implements LuxRoomService<LuxRoom> {
    @Override
    public void clean(LuxRoom room) {
        System.out.println("Люксовая комната №" + room.roomNumber + " очищена премиум-сервисом.");
    }

    @Override
    public void reserve(LuxRoom room) {
        if (room.isBooked) {
            throw new RoomAlreadyBookedException(
                    "Люкс №" + room.roomNumber + " уже забронирован."
            );
        }
        room.isBooked = true;
        System.out.println("Люкс №" + room.roomNumber + " забронирован.");
    }

    @Override
    public void free(LuxRoom room) {
        if (!room.isBooked) {
            System.out.println(" Люкс №" + room.roomNumber + " уже свободен.");
            return;
        }
        room.isBooked = false;
        System.out.println("Люкс №" + room.roomNumber + " освобождён. Приятного дня!");
    }

    @Override
    public void foodDelivery(LuxRoom room, String... items) {
        String list = (items == null || items.length == 0) ? "шеф-меню" : String.join(", ", items);
        System.out.println(" Доставка в люкс №" + room.roomNumber + ": " + list);
    }
}