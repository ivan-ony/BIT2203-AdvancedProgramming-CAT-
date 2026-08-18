/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.rmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIClient {

    public static void main(String[] args) {

        try {
            Registry registry =
                    LocateRegistry.getRegistry("localhost", 1099);

            TemperatureConverter converter =
                    (TemperatureConverter)
                    registry.lookup("TemperatureConverter");

            double celsius = 25.0;

            double fahrenheit =
                    converter.celsiusToFahrenheit(celsius);

            System.out.println(
                    celsius + "°C = " + fahrenheit + "°F"
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}