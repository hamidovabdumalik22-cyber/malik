package entity;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Card {
    private String id;
    private String phone;
    private String number;
    private double balance;
}
