package org.example.textanalyzer;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

@WebService
public interface TextAnalyzer {
    @WebMethod(operationName = "contador-palabras")
    @WebResult(name = "resultado")
    int wordCounter(@WebParam(name = "texto") String text);

    @WebMethod(operationName = "contador-caracteres")
    @WebResult(name = "resultado")
    int charCounter(@WebParam(name = "texto") String text);

    @WebMethod(operationName = "contador-frases")
    @WebResult(name = "resultado")
    int phraseCounter(@WebParam(name = "texto") String text);

    @WebMethod(operationName = "apariciones-palabra")
    @WebResult(name = "resultado")
    int wordOcurrences(@WebParam(name = "texto") String text, @WebParam(name= "palabra") String word);

    @WebMethod(operationName = "palabra-mas-usada")
    @WebResult(name = "resultado")
    String mostUsedWord(@WebParam(name = "texto") String text);

    @WebMethod(operationName = "palabra-menos-usada")
    @WebResult(name = "resultado")
    String leastUsedWord(@WebParam(name = "texto") String text);

    @WebMethod(operationName = "reemplazar-palabra")
    @WebResult(name = "resultado")
    String replaceWord(@WebParam(name = "texto") String text, @WebParam(name= "palabra-antes") String wordBefore, @WebParam(name= "palabra-despues") String wordAfter);
}
