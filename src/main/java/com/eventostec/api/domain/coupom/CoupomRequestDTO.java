package com.eventostec.api.domain.coupom;

import java.util.Date;
import java.util.UUID;

public record CoupomRequestDTO(
        String code,
        Double discount,
        Date validade,
        UUID eventId
) {}


