package com.eventostec.api.controller;

import com.eventostec.api.domain.coupom.Coupom;
import com.eventostec.api.domain.coupom.CoupomRequestDTO;
import com.eventostec.api.service.CoupomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/coupons")
public class CoupomController {

    @Autowired
    private CoupomService coupomService;

    @PostMapping
    public ResponseEntity<Coupom> createCoupom(@RequestBody CoupomRequestDTO data) {
        Coupom newCoupom = coupomService.createCoupom(data);
        return ResponseEntity.ok(newCoupom);
    }
}
