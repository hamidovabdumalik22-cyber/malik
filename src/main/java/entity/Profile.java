package entity;

import enums.Step;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class Profile {
    private Long id;
    private String name;
    private int age;
    private String phone;
    private Step step;

    @Override
    public String toString() {
        return "%d#%s#%d#%s%n".formatted(id, name, age, phone);
    }
}
