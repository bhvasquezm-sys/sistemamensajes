package com.mycompany.sistemamens;

public class MensajeTest {
    public static void main(String[] args) {
        Mensaje m = new Mensaje("Test");
        System.out.println(m.getContenido().equals("Test") ? "OK" : "FAIL");
    }
}
