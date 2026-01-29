public class Main {

    public static void main(String[] args) {

        System.out.println("Система управления пользователями запущена");

        UserManager manager = new UserManager();

        User user1 = new User(
                "Аманат",
                "amanatsafin07@gmail.com",
                "User"
        );

        manager.addUser(user1);
        System.out.println("Пользователь добавлен");

        manager.updateUser(
                "amanat@mail.ru",
                "Аманат Сафин",
                "Admin"
        );
        System.out.println("Попытка обновления выполнена");

        manager.removeUser("amanat@mail.com");
        System.out.println("Попытка удаления выполнена");

        manager.removeUser("amanatsafin07@gmail.com");
        System.out.println("Пользователь удалён");

        System.out.println("Работа завершена");
    }
}
