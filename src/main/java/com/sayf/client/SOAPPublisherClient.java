package com.sayf.client;
import com.sayf.model.Person;
import javax.xml.ws.Service;
import javax.xml.namespace.QName;
import java.net.MalformedURLException;
import java.net.URL;
import com.sayf.service.PersonService;


public class SOAPPublisherClient {
    public static void main(String[] args) throws MalformedURLException {
        URL wsdlURL = new URL("http://localhost:8000/ws/person?wsdl");
        QName qname = new QName("http://service.sayf.com/", "PersonServiceImplService");        Service service = Service.create(wsdlURL, qname);
        PersonService ps = service.getPort(PersonService.class);
        Person p1 = new Person();
        p1.setName("Mouna") ;
        p1.setAge(20);
        p1.setId(1);
        Person p2=new Person();
        p2.setName("Sayf") ;
        p2.setAge(22);
        p2.setId(2);
        Person p3=new Person();
        p3.setName("Yosr") ;
        p3.setAge(21);
        p3.setId(3);
        System.out.println("Added Person status: "+ps.addPerson(p1));
        System.out.println("Added Person status: "+ps.addPerson(p2));
        System.out.println("Added Person status: "+ps.addPerson(p3));



    }
}
