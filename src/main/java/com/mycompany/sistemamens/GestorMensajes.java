package com.mycompany.sistemamens;

public class GestorMensajes {

    public void enviarMensaje(String contenido) {
        Mensaje mensaje = new Mensaje(contenido);
        System.out.println("Enviando mensaje: " + mensaje.getContenido());
    }
}
