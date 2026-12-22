import java.util.Optional;

public class Main {
    public static void main(String[] args) {
      String username = null;
      String name = "Mythili";
    //   Optional<String> user = Optional.ofNullable(username);
    //   System.out.println(user.isPresent());
    //   System.out.println(user.isEmpty());
    //   user.isPresent(name->System.out.print("welcome" + name );)
    //  System.out.println(
    //   user.orElseGet(()->" default value")
    //  );
        // Optional<String> user1 = Optional.of(name);
        // System.out.print(user1.get());
        // Optional<String> user1 = Optional.ofNullable(username)
        Optional<String> user1 = Optional.empty();
        System.out.println(user1.orElse("There is no data"));
    }
}