package repository;

import entity.Profile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

public class ProfileRepo {
    private final Path userPath = Path.of("src/main/resources/users.txt");

    public Optional<Profile> getProfileById(Long id) {
        try {
            List<String> strings = Files.readAllLines(userPath);
            for (String string : strings) {
                String[] split = string.split("#");
                if (id == Long.parseLong(split[0])) {
                    return Optional.of(Profile.builder().id(Long.parseLong(split[0])).name(split[1]).age(Integer.parseInt(split[2])).phone(split[3]).build());

                }
            }
        } catch (Exception e) {

        }
        return Optional.empty();
    }
}
