
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        EconomyRoom economy = new EconomyRoom(101, 2, false, Prices.ECONOMY);
        EconomyRoom eco = new EconomyRoom(105);
        StandardRoom standard = new StandardRoom(201, 3, false, Prices.STANDARD);
        LuxRoom lux = new LuxRoom(301, 4, false, Prices.LUX);
        UltraLuxRoom ultra = new UltraLuxRoom(401, 5, true, Prices.ULTRALUX);



        System.out.println(" Комнаты созданы ");
        System.out.println(economy);
        System.out.println(eco);
        System.out.println(standard);
        System.out.println(lux);
        System.out.println(ultra);


        System.out.println("\n RoomService: clean / reserve / free ");
        HotelRoomService hotelService = new HotelRoomService();

        hotelService.clean(economy);
        hotelService.reserve(economy);
        hotelService.free(economy);
        hotelService.free(economy);

        System.out.println("\n Исключение при повторном бронировании уже забронированной комнаты ");
        try {
            hotelService.reserve(ultra);
        } catch (RoomAlreadyBookedException ex) {
            System.out.println("Поймано исключение: " + ex.getMessage());
        }

        hotelService.free(ultra);
        hotelService.reserve(ultra);


        System.out.println("\n 9. Один и тот же сервис работает для ЛЮБОГО подкласса Room ");
        List<Room> mixed = new ArrayList<>();
        mixed.add(economy);
        mixed.add(standard);
        mixed.add(lux);
        mixed.add(ultra);

        for (Room r : mixed) {
            hotelService.clean(r);
        }

        System.out.println("\n Доп. LuxRoomService: доставка еды только для (Ultra)Lux ");
        LuxService vip = new LuxService();

        vip.clean(lux);
        vip.reserve(lux);
        vip.foodDelivery(lux, "Филе-миньон", "Цезарь", "Эспрессо");

        vip.free(ultra);
        vip.reserve(ultra);
        vip.foodDelivery(ultra, "Мохито", "Тарталетки с лососем");

    }
}