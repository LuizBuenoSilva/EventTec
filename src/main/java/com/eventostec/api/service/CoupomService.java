package com.eventostec.api.service;

import com.eventostec.api.domain.coupom.Coupom;
import com.eventostec.api.domain.coupom.CoupomRequestDTO;
import com.eventostec.api.domain.event.Event;
import com.eventostec.api.repositories.CoupomRepository;
import com.eventostec.api.repositories.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CoupomService {

    @Autowired
    private CoupomRepository coupomRepository;

    @Autowired
    private EventRepository eventRepository;

    public Coupom createCoupom(CoupomRequestDTO data) {
        Event event = eventRepository.findById(data.eventId())
                .orElseThrow(() -> new RuntimeException("Evento não encontrado."));

        Coupom coupom = new Coupom();
        coupom.setCode(data.code());
        coupom.setDiscount(data.discount());
        coupom.setValidade(data.validade());
        coupom.setEvent(event);

        return coupomRepository.save(coupom);
    }
}
