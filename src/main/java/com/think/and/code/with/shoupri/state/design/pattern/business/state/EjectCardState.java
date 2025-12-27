package com.think.and.code.with.shoupri.state.design.pattern.business.state;

import com.think.and.code.with.shoupri.chain.of.responsibility.response.MoneyDenomination;
import com.think.and.code.with.shoupri.state.design.pattern.business.ATMMachine;
import com.think.and.code.with.shoupri.state.design.pattern.model.Card;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import static com.think.and.code.with.shoupri.state.design.pattern.ATMStateName.EJECT_CARD_STATE;
import static com.think.and.code.with.shoupri.state.design.pattern.ATMStateName.IDELE_STATE;

@RequiredArgsConstructor
@Component
public class EjectCardState implements ATMState {

    @Override
    public String getStateName() {
        return EJECT_CARD_STATE.name();
    }

    @Override
    public void insertCard(Card card, ATMMachine atmMachine) {
        throw new IllegalArgumentException("Transaction is cancelled/completed. Please collect your card.");
    }

    @Override
    public void ejectCard(ATMMachine atmMachine) {
        System.out.printf("Please collect your card.%n");
        atmMachine.setAtmState(atmMachine.getAtmStateMap().get(IDELE_STATE.name()));
        atmMachine.setAmount(0L);
        atmMachine.setRetryAttempt(3);
        atmMachine.setCard(null);
    }

    @Override
    public void enterPin(int pin, ATMMachine atmMachine) {
        throw new IllegalArgumentException("Transaction is cancelled/completed. Please collect your card.");
    }

    @Override
    public void cancelTransaction(ATMMachine atmMachine) {
        throw new IllegalArgumentException("Transaction is already cancelled. Please collect your card.");
    }

    @Override
    public MoneyDenomination requestCash(Long amount, ATMMachine atmMachine) {
        throw new IllegalArgumentException("Transaction is cancelled/completed. Please collect your card.");
    }
}
