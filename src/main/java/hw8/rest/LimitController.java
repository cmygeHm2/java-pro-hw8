package hw8.rest;

import hw8.dto.LimitReservationResponseDto;
import hw8.dto.LimitResponseDto;
import hw8.dto.ReservationRequestBody;
import hw8.service.LimitsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/limits")
public class LimitController {

    private final LimitsService limitsService;

    @PostMapping(value = "/reserve", consumes = "application/json")
    public LimitReservationResponseDto reserveLimit(@RequestBody @Valid ReservationRequestBody requestBody) {
        UUID reservationUuid = limitsService.reserveLimit(requestBody);
        return new LimitReservationResponseDto(reservationUuid);
    }

    @PostMapping(value = "/commit/{uuid}")
    public LimitResponseDto commitReservation(@PathVariable(value = "uuid") UUID uuid) {
        var limit = limitsService.commitReservation(uuid);
        return new LimitResponseDto(limit.getClientId(), limit.getClientLimit());
    }

}
