package com.think.and.code.with.shoupri.state.design.pattern.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Card {
    private String name;
    private String number;
    private int cvv;
    private Date expiry;
}
