package br.com.erudio.controller;

import br.com.erudio.enviroment.InstanceInformationService;
import br.com.erudio.model.Exchange;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping(value = "exchange-service", produces = MediaType.APPLICATION_JSON_VALUE)
public class ExchangeController {
    @Autowired
    InstanceInformationService instanceInformationService;

    @GetMapping(value = "{amount}/{from}/{to}")
    public Exchange getExchange(
            @PathVariable("amount") BigDecimal amount,
            @PathVariable("from") String from,
            @PathVariable("to") String to
    ){
        return new Exchange(1L, from, to, BigDecimal.ONE,
                BigDecimal.ONE, String.format("PORT {%s}", instanceInformationService.retrieveServerPort()));
    }
}
