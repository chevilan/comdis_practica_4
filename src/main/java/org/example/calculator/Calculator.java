package org.example.calculator;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

import java.util.List;

@WebService
public interface Calculator {
    @WebMethod(operationName = "suma")
    @WebResult(name = "resultado")
    int sum(@WebParam(name = "sumando1") int a, @WebParam(name = "sumando2") int b);

    @WebMethod(operationName = "resta")
    @WebResult(name = "resultado")
    int sub(@WebParam(name = "minuendo") int a, @WebParam(name= "sustraendo") int b);

    @WebMethod(operationName = "multiplicacion")
    @WebResult(name = "resultado")
    int mul(@WebParam(name = "producto1") int a, @WebParam(name= "producto2") int b);

    @WebMethod(operationName = "division")
    @WebResult(name = "resultado")
    float div(@WebParam(name = "divisor") int a, @WebParam(name= "dividendo") int b);

    @WebMethod(operationName = "potencia")
    @WebResult(name = "resultado")
    int pow(@WebParam(name = "base") int a, @WebParam(name= "exponente") int b);

    @WebMethod(operationName = "raiz")
    @WebResult(name = "resultado")
    float root(@WebParam(name = "radicando") int a);

    @WebMethod(operationName = "maximo")
    @WebResult(name = "resultado")
    int max(@WebParam(name = "lista") List<Integer> a);

    @WebMethod(operationName = "minimo")
    @WebResult(name = "resultado")
    int min(@WebParam(name = "lista") List<Integer> a);

    @WebMethod(operationName = "media")
    @WebResult(name = "resultado")
    float mean(@WebParam(name = "lista") List<Integer> a);

    @WebMethod(operationName = "mediana")
    @WebResult(name = "resultado")
    float median(@WebParam(name = "lista") List<Integer> a);

    @WebMethod(operationName = "moda")
    @WebResult(name = "resultado")
    int mode(@WebParam(name = "lista") List<Integer> a);

    @WebMethod(operationName = "desviacion-tipica")
    @WebResult(name = "resultado")
    float standDeviation(@WebParam(name = "lista") List<Integer> a);
}
