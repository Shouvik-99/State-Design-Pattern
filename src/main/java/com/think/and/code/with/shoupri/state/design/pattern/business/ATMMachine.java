package com.think.and.code.with.shoupri.state.design.pattern.business;

import com.think.and.code.with.shoupri.chain.of.responsibility.response.MoneyDenomination;
import com.think.and.code.with.shoupri.state.design.pattern.business.state.ATMState;
import com.think.and.code.with.shoupri.state.design.pattern.business.state.IdleState;
import com.think.and.code.with.shoupri.state.design.pattern.model.Card;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.think.and.code.with.shoupri.state.design.pattern.ATMStateName.EJECT_CARD_STATE;

@Data
@Component
@RequiredArgsConstructor
public class ATMMachine {

    private final List<ATMState> atmStates;
    private ATMState atmState = new IdleState();
    private Card card;
    private Long amount;
    private int retryAttempt=3;

    public Map<String, ATMState> getAtmStateMap() {
        return atmStates.stream()
                .collect(Collectors.toMap(
                        ATMState::getStateName, atmState -> atmState));
    }

    public void startATM(Card card) {
        atmState.insertCard(card, this);
    }

    public void acceptPin(int pin) {
        atmState.enterPin(pin, this);
    }

    public MoneyDenomination withdrawCash(Long amount) {
        return atmState.requestCash(amount, this);
    }

    public void cancelTransaction() {
        atmState.cancelTransaction(this);
    }

}
