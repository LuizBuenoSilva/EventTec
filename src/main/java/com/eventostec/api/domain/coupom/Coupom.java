package com.eventostec.api.domain.coupom;

import com.eventostec.api.domain.event.Event;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.UUID;

@Entity
@Table(name = "coupom")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Coupom {

    @Id
    @GeneratedValue
    private UUID id;

    private String code;

    private Double discount;

    private Date validade;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;
}

