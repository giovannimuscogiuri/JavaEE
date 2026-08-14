package com.ekoclub.gestion.dao;
import com.ekoclub.gestion.model.Person;
import com.ekoclub.gestion.model.Role;
import com.ekoclub.gestion.util.SecurityUtils;
import java.sql.*;
import java.util.*;

public class PersonDAO {
    public List<Person> getAllPersons() {
        List<Person> ls = new ArrayList<>();
        try(Connection c=DatabaseConnection.getConnection();
            Statement s=c.createStatement();
            ResultSet rs=s.executeQuery("SELECT * FROM person")) {
            while(rs.next()){
                Person p = mapPerson(rs);
                loadRoles(p, c);
                ls.add(p);
            }
        } catch(Exception e){ e.printStackTrace(); }
        return ls;
    }

    public Person authenticate(String email, String hashedPassword) {
        try(Connection c=DatabaseConnection.getConnection();
            PreparedStatement ps=c.prepareStatement("SELECT * FROM person WHERE email=? AND password=?")) {
            ps.setString(1, email);
            ps.setString(2, hashedPassword);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Person p = mapPerson(rs);
                    loadRoles(p, c);
                    return p;
                }
            }
        } catch(Exception e){ e.printStackTrace(); }
        return null;
    }

    public void savePerson(Person p, Long roleId) {
        try(Connection c=DatabaseConnection.getConnection();
            PreparedStatement ps=c.prepareStatement("INSERT INTO person (first_name, last_name, email, joined_date, password) VALUES (?,?,?,?,?)", Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1,p.getFirstName());
            ps.setString(2,p.getLastName());
            ps.setString(3,p.getEmail());
            ps.setDate(4,p.getJoinedDate()!=null?java.sql.Date.valueOf(p.getJoinedDate()):null);
            ps.setString(5, SecurityUtils.hashSHA256(p.getPassword() != null && !p.getPassword().isEmpty() ? p.getPassword() : "password123"));
            ps.executeUpdate();

            // Assign role
            long rId = (roleId != null) ? roleId : 2L; // Default to UTENTE
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    long id = rs.getLong(1);
                    p.setId(id);
                    try (PreparedStatement rps = c.prepareStatement("INSERT INTO person_role (person_id, role_id) VALUES (?, ?)")) {
                        rps.setLong(1, id);
                        rps.setLong(2, rId);
                        rps.executeUpdate();
                    }
                }
            }
        } catch(Exception e){ e.printStackTrace(); }
    }

    private Person mapPerson(ResultSet rs) throws SQLException {
        Person p=new Person();
        p.setId(rs.getLong("id"));
        p.setFirstName(rs.getString("first_name"));
        p.setLastName(rs.getString("last_name"));
        p.setEmail(rs.getString("email"));
        if(rs.getDate("joined_date")!=null) p.setJoinedDate(rs.getDate("joined_date").toLocalDate());
        return p;
    }

    private void loadRoles(Person p, Connection c) throws SQLException {
        try (PreparedStatement ps = c.prepareStatement("SELECT r.* FROM role r JOIN person_role pr ON r.id = pr.role_id WHERE pr.person_id = ?")) {
            ps.setLong(1, p.getId());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Role role = new Role();
                    role.setId(rs.getLong("id"));
                    role.setName(rs.getString("name"));
                    role.setDescription(rs.getString("description"));
                    p.getRoles().add(role);
                }
            }
        }
    }
}
