package com.microservies.currency_exchange_service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CurrancyExchangeController{

    private Logger logger = LoggerFactory.getLogger(CurrancyExchangeController.class);
    @Autowired
    private Environment environment;

    @Autowired
    private CurrencyExchangeRepository currencyExchangeRepository;

    @GetMapping("/currency-exchange/from/{from}/to/{to}")
    public CurrencyExchange getCurrenyExchange (@PathVariable String from, @PathVariable String to){
        
        logger.info("getCurrenyExchange called with {} to {}", from, to);
        
        // CurrencyExchange currencyExchange = new CurrencyExchange(100L, from, to, BigDecimal.valueOf(90));
        CurrencyExchange currencyExchange = currencyExchangeRepository.findByFromAndTo(from, to);

        if(currencyExchange == null){
            throw new RuntimeException("Unable to find data for " + from + " to " + to);
        }
        
        String port=environment.getProperty("local.server.port");
        currencyExchange.setEnvironment(port);
        
        return currencyExchange;
    }
}