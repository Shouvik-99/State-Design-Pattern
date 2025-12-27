package com.think.and.code.with.shoupri.state.design.pattern.business.state;

import com.think.and.code.with.shoupri.chain.of.responsibility.response.MoneyDenomination;
import com.think.and.code.with.shoupri.state.design.pattern.business.ATMMachine;
import com.think.and.code.with.shoupri.state.design.pattern.client.MoneyWithdrawClient;
import com.think.and.code.with.shoupri.state.design.pattern.model.Card;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import static com.think.and.code.with.shoupri.state.design.pattern.ATMStateName.CASH_DISPENSE_STATE;
import static com.think.and.code.with.shoupri.state.design.pattern.ATMStateName.EJECT_CARD_STATE;

@Component
@RequiredArgsConstructor
public class CashWithDrawlState implements ATMState {

    private final MoneyWithdrawClient moneyWithdrawClient;

    @Override
    public String getStateName() {
        return CASH_DISPENSE_STATE.name();
    }

    @Override
    public void insertCard(Card card, ATMMachine atmMachine) {
        throw new IllegalArgumentException("Card is already inserted.");
    }

    @Override
    public void ejectCard(ATMMachine atmMachine) {
        throw new IllegalArgumentException("Cannot eject card during cash withdrawal. Please cancel the transaction first.");
    }

    @Override
    public void enterPin(int pin, ATMMachine atmMachine) {
        throw new IllegalArgumentException("PIN already entered. Processing cash withdrawal...");
    }

    @Override
    public void cancelTransaction(ATMMachine atmMachine) {
        System.out.println("Transaction cancelled. Ejecting card...");
        atmMachine.setAtmState(atmMachine.getAtmStateMap().get(EJECT_CARD_STATE.name()));
        atmMachine.getAtmState().ejectCard(atmMachine);
    }

    @Override
    public MoneyDenomination requestCash(Long amount, ATMMachine atmMachine) {
        MoneyDenomination moneyDenomination;
        try {
            atmMachine.setAmount(amount);
            atmMachine.setAtmState(atmMachine.getAtmStateMap().get(EJECT_CARD_STATE.name()));
            atmMachine.getAtmState().ejectCard(atmMachine);
            moneyDenomination = moneyWithdrawClient.withdrawAmount(amount);
            //downStream call to bank service to dispense cash
        } catch (Exception exception) {
            System.out.println("Error during cash withdrawal: " + exception.getMessage());
            atmMachine.setAtmState(atmMachine.getAtmStateMap().get(EJECT_CARD_STATE.name()));
            atmMachine.getAtmState().ejectCard(atmMachine);
            moneyDenomination = MoneyDenomination.builder().mesage(exception.getMessage()).build();
        }
        return moneyDenomination;
    }
}
