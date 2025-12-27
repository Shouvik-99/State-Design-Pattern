package com.think.and.code.with.shoupri.state.design.pattern.business.state;

import com.think.and.code.with.shoupri.chain.of.responsibility.response.MoneyDenomination;
import com.think.and.code.with.shoupri.state.design.pattern.business.ATMMachine;
import com.think.and.code.with.shoupri.state.design.pattern.model.Card;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import static com.think.and.code.with.shoupri.state.design.pattern.ATMStateName.IDELE_STATE;
import static com.think.and.code.with.shoupri.state.design.pattern.ATMStateName.INSERT_CARD_STATE;

@RequiredArgsConstructor
@Component
public class IdleState implements ATMState {

    @Override
    public String getStateName() {
        return IDELE_STATE.name();
    }

    @Override
    public void insertCard(Card card, ATMMachine atmMachine) {
        atmMachine.setCard(card);
        atmMachine.setAtmState(atmMachine.getAtmStateMap().get(INSERT_CARD_STATE.name()));
        System.out.println("ATM initialized with card: " + card.getNumber());
    }

    @Override
    public void ejectCard(ATMMachine atmMachine) {
        throw new IllegalArgumentException("No card inserted to eject.");
    }

    @Override
    public void enterPin(int pin, ATMMachine atmMachine) {
        throw new IllegalArgumentException("No card inserted. Please insert a card first.");
    }

    @Override
    public void cancelTransaction(ATMMachine atmMachine) {
        throw new IllegalArgumentException("No transaction to cancel.");
    }

    @Override
    public MoneyDenomination requestCash(Long amount, ATMMachine atmMachine) {
        throw new IllegalArgumentException("No card inserted. Please insert a card first.");
    }
}
