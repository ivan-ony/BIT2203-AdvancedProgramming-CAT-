/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.rmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIServer {

    public static void main(String[] args) {

        try {
            TemperatureConverterImpl converter =
                    new TemperatureConverterImpl();

            Registry registry = LocateRegistry.createRegistry(1099);

            registry.rebind("TemperatureConverter", converter);

            System.out.println(
                    "Temperature Converter RMI Server is running..."
            );

            System.out.println(
                    "Service bound as: TemperatureConverter"
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
