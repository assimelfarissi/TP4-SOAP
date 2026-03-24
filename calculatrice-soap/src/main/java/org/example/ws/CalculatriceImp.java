
package org.example.ws;

import javax.jws.WebService;

@WebService(endpointInterface = "org.example.ws.ICalculatrice")
public class CalculatriceImp implements ICalculatrice {

    public double add(double x, double y) { return x + y; }
    public double multiply(double x, double y) { return x * y; }
    public double subtract(double x, double y) { return x - y; }

    public double divide(double x, double y) {
        if(y == 0) throw new ArithmeticException("Division par zéro");
        return x / y;
    }
}
