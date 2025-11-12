package org.example;

import jakarta.xml.ws.Endpoint;
import org.example.calculator.Calculator;
import org.example.calculator.CalculatorImpl;
import org.example.textanalyzer.TextAnalyzer;
import org.example.textanalyzer.TextAnalyzerImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Server {
    private static final Logger logger = LoggerFactory.getLogger(Server.class);

    public static void main(String[] args) {
        Calculator calc = new CalculatorImpl();
        String address = "http://localhost:8080/calculator";
        Endpoint.publish(address, calc);
        logger.info("Server published at {}", address);
        TextAnalyzer textAnalyzer = new TextAnalyzerImpl();
        address = "http://localhost:8080/text-analyzer";
        Endpoint.publish(address, textAnalyzer);
        logger.info("Server published at {}", address);
    }
}
