package com.think.and.code.with.shoupri.state.design.pattern.controller;

import com.think.and.code.with.shoupri.chain.of.responsibility.response.MoneyDenomination;
import com.think.and.code.with.shoupri.state.design.pattern.business.ATMMachine;
import com.think.and.code.with.shoupri.state.design.pattern.model.Card;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.think.and.code.with.shoupri.state.design.pattern.ATMStateName.EJECT_CARD_STATE;

@RestController
@RequestMapping("/execute")
@RequiredArgsConstructor
public class ATMController {

    private final ATMMachine atmMachine;

    @PostMapping(path = "/startATM")
    public ResponseEntity<String> startATM(@RequestBody Card cardRequest) {
        try {
            atmMachine.startATM(cardRequest);
            return ResponseEntity.ok("ATM Started");
        } catch (RuntimeException e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @PostMapping(path = "/acceptPin")
    public ResponseEntity<String> acceptPin(@RequestBody int pin) {
        try {
            atmMachine.acceptPin(pin);
            return ResponseEntity.ok("PIN Accepted");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @PostMapping(path = "/withdrawCash")
    public ResponseEntity<?> withdrawCash(@RequestBody Long amount) {
        try {
            return ResponseEntity.ok(atmMachine.withdrawCash(amount));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @PostMapping(path = "/cancelTransaction")
    public ResponseEntity<String> cancelTransaction() {
        try {
            atmMachine.cancelTransaction();
            return ResponseEntity.ok("Transaction Cancelled");
        } catch (RuntimeException e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }


}
