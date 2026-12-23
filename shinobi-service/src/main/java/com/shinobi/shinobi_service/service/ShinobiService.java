package com.shinobi.shinobi_service.service;

import com.shinobi.shinobi_service.dto.request.CreateShinobi;
import com.shinobi.shinobi_service.dto.request.UpdateShinobi;
import com.shinobi.shinobi_service.dto.response.ShinobiResponse;

import java.util.List;
import java.util.UUID;

public interface ShinobiService {

    ShinobiResponse create(CreateShinobi request);

    ShinobiResponse getById(UUID id);

    List<ShinobiResponse> getAll();

    ShinobiResponse update(
            UUID id,
            UpdateShinobi request
    );

    void delete(UUID id);
}
