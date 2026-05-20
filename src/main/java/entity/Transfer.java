package entity;

import enums.TransferStep;
import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Transfer {
    private String id;
    private String fromCard;
    private String toCard;
    private double amount;
    private LocalDateTime date;
    private TransferStep step;
}
