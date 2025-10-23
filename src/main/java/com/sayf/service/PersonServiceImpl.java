package com.sayf.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.jws.WebService;

import com.sayf.db.ConnexionDB;
import com.sayf.model.Person;
//j'ai utilisé des "prepared statements" pour les requetes pour proteger contre l'injection sql
@WebService(endpointInterface = "com.sayf.service.PersonService",
        targetNamespace = "http://service.sayf.com/")
public class PersonServiceImpl implements PersonService {

    private final Connection cn = ConnexionDB.getConnexion();


    @Override
    public boolean addPerson(Person p) {
        String sql = "INSERT INTO person(name, age) VALUES (?, ?)";
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setInt(2, p.getAge());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error adding person");
            return false;
        }
    }

    @Override
    public boolean deletePerson(int id) {
        String sql = "DELETE FROM person WHERE id = ?";
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error deleting person");
            return false;
        }
    }

    @Override
    public Person getPersonByName(String name) {
        String sql = "SELECT id, name, age FROM person WHERE name = ?";
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Person(rs.getInt("id"), rs.getString("name"), rs.getInt("age"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error getting person by name");
        }
        return null;
    }

    @Override
    public Person getPerson(int id) {
        String sql = "SELECT id, name, age FROM person WHERE id = ?";
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Person(rs.getInt("id"), rs.getString("name"), rs.getInt("age"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error getting person by id");
        }
        return null;
    }

    @Override
    public Person[] getAllPersons() {
        String sql = "SELECT id, name, age FROM person";
        List<Person> list = new ArrayList<>();
        try (Statement st = cn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Person(rs.getInt("id"), rs.getString("name"), rs.getInt("age")));
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error getting all persons");
        }
        return list.toArray(new Person[0]);
    }
}
