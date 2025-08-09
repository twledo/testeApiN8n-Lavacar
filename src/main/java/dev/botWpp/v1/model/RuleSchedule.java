package dev.botWpp.v1.model;

import dev.botWpp.v1.model.enuns.ToTurn;
import dev.botWpp.v1.model.enuns.TypeDate;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class RuleSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private TypeDate typeDate;

    @Enumerated(EnumType.STRING)
    private ToTurn toTurn;

    private Integer limitCarPerDay;
}
