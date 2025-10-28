@DeprecatedEx(message = "Используйте класс NewService вместо этого")
public class OldService {

    @DeprecatedEx(message = "Вместо этого вызовите метод doWork() из NewService")
    public void oldMethod() {
        System.out.println("Старый метод OldService");
    }
}