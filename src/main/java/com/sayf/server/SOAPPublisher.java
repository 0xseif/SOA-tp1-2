package com.sayf.server;
import com.sayf.service.PersonServiceImpl;

import javax.xml.ws.Endpoint;

public class SOAPPublisher {
    public static void main(String[] args) {
        Endpoint.publish("http://localhost:8000/ws/person", new PersonServiceImpl());
        System.out.println("Service running");
    }
}
