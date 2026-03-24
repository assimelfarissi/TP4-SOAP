package org.example;

import com.example.client.CalculatriceImpService;
import com.example.client.ICalculatrice;

public class Main {
    public static void main(String[] args) {
        try {
            CalculatriceImpService service = new CalculatriceImpService();
            ICalculatrice port = service.getCalculatriceImpPort();
            
            System.out.println("Addition: " + port.add(10, 5));
            System.out.println("Multiplication: " + port.multiply(10, 5));
            System.out.println("Soustraction: " + port.subtract(10, 5));
            System.out.println("Division: " + port.divide(10, 5));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}