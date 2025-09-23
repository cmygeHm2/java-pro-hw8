package hw8.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;

@AllArgsConstructor
@Getter
public class LimitResponseDto {
    private Long clientId;
    private BigDecimal clientLimit;
}
