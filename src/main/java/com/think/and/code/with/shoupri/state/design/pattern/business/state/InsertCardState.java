package com.think.and.code.with.shoupri.state.design.pattern.business.state;

import com.think.and.code.with.shoupri.chain.of.responsibility.response.MoneyDenomination;
import com.think.and.code.with.shoupri.state.design.pattern.business.ATMMachine;
import com.think.and.code.with.shoupri.state.design.pattern.model.Card;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

import static com.think.and.code.with.shoupri.state.design.pattern.ATMStateName.*;

@RequiredArgsConstructor
@Component
public class InsertCardState implements ATMState {

    @Override
    public String getStateName() {
        return INSERT_CARD_STATE.name();
    }

    @Override
    public void insertCard(Card card, ATMMachine atmMachine) {
        throw new IllegalArgumentException("Card is already inserted.");
    }

    @Override
    public void ejectCard(ATMMachine atmMachine) {
        throw new IllegalArgumentException("Please cancel the ongoing transaction.");
    }

    @Override
    public void enterPin(int pin, ATMMachine atmMachine) {
        if (!isValidPin(pin, atmMachine)) {
            int retryAttempt = atmMachine.getRetryAttempt();
            if (retryAttempt <= 0) {
                cancelTransaction(atmMachine);
                throw new RuntimeException("Max retry exhausted. Ejecting card...");
            }
            System.out.println("Invalid PIN. Please try again. Remaining attempts: " + retryAttempt);
            atmMachine.setRetryAttempt(retryAttempt - 1);
            throw new IllegalArgumentException("Invalid PIN.");
        };
        atmMachine.setAtmState(atmMachine.getAtmStateMap().get(CASH_DISPENSE_STATE.name()));
    }

    @Override
    public void cancelTransaction(ATMMachine atmMachine) {
        System.out.println("Transaction cancelled. Ejecting card...");
        atmMachine.setAtmState(atmMachine.getAtmStateMap().get(EJECT_CARD_STATE.name()));
        atmMachine.getAtmState().ejectCard(atmMachine);
    }

    @Override
    public MoneyDenomination requestCash(Long amount, ATMMachine atmMachine) {
        throw new IllegalArgumentException("Please enter PIN before requesting cash.");
    }

    private boolean isValidPin(int pin, ATMMachine atmMachine) {
        return Optional.ofNullable(atmMachine.getCard()).map(card -> pin == card.getCvv())
                .orElse(false);
    }

}
