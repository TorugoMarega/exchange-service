package br.com.erudio.controller;

import br.com.erudio.enviroment.InstanceInformationService;
import br.com.erudio.model.Exchange;
import br.com.erudio.repository.IExchangeRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping(value = "exchange-service", produces = MediaType.APPLICATION_JSON_VALUE)
@Slf4j
public class ExchangeController {
    @Autowired
    InstanceInformationService instanceInformationService;

    @Autowired
    IExchangeRepository exchangeRepository;

    @GetMapping(value = "{amount}/{from}/{to}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Exchange getExchange(
            @PathVariable("amount") BigDecimal amount,
            @PathVariable("from") String from,
            @PathVariable("to") String to
    ){
        log.info("method=getExchange status=start from={} to={}", from, to);
        try {
            Exchange exchange = exchangeRepository.findByFromAndTo(from, to);
            if(exchange == null) throw  new RuntimeException("Currency Unsupported");
            log.info("method=getExchange status=success from={} to={}", from, to);
            BigDecimal conversionFactor = exchange.getConversionFactor();
            BigDecimal convertedValue = conversionFactor.multiply(amount);
            exchange.setConvertedValue(convertedValue);
            exchange.setEnviroment(String.format("PORT %s", instanceInformationService.retrieveServerPort()));

            return exchange;
        }
        catch (Exception e) {
            log.error("method=getExchange status=error from={} to={} message={}", from, to, e.getMessage(), e);
            return null;
        }
    }
}
