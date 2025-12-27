package com.think.and.code.with.shoupri.state.design.pattern.business.state;

import com.think.and.code.with.shoupri.chain.of.responsibility.response.MoneyDenomination;
import com.think.and.code.with.shoupri.state.design.pattern.business.ATMMachine;
import com.think.and.code.with.shoupri.state.design.pattern.model.Card;

public interface ATMState {

    String getStateName();
    void insertCard(Card card, ATMMachine atmMachine);
    void ejectCard(ATMMachine atmMachine);
    void enterPin(int pin, ATMMachine atmMachine);
    void cancelTransaction(ATMMachine atmMachine);
    MoneyDenomination requestCash(Long amount, ATMMachine atmMachine);

}
