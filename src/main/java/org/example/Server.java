package org.example;

import jakarta.xml.ws.Endpoint;
import org.example.calculator.Calculator;
import org.example.calculator.CalculatorImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Server {
    private static final Logger logger = LoggerFactory.getLogger(Server.class);

    public static void main(String[] args) {
        Calculator calc = new CalculatorImpl();
        String address = "http://localhost:8080/calculator";
        Endpoint.publish(address, calc);
        logger.info("Server published at {}", address);
    }
}
