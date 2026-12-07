package org.dm.service;

import org.dm.dao.CurrencyDao;
import org.dm.dto.CurrencyDto;
import org.dm.model.Currency;
import java.util.ArrayList;
import java.util.List;

public class CurrencyService {

    private final CurrencyDao dao = new CurrencyDao();

    public List<CurrencyDto> findAll(){
        List<CurrencyDto> currenciesDtos = new ArrayList<>();
        for (Currency currency: dao.findAll()){
            currenciesDtos.add(toDto(currency));
        }

        return currenciesDtos;
    }

    private CurrencyDto toDto(Currency currency){
        return new CurrencyDto(
                currency.id(),
                currency.fullName(),
                currency.code(),
                currency.sign()
        );
    }
}
