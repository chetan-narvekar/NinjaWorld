package com.shinobi.shinobi_service.dto.response;

import com.shinobi.shinobi_service.enums.ChakraNature;
import com.shinobi.shinobi_service.enums.NinjaRank;

import java.util.UUID;

public record ShinobiResponse(
        UUID id,
        String name,
        String village,
        NinjaRank rank,
        ChakraNature chakraNature,
        String team
) {
}
