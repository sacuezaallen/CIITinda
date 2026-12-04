/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ciitinda;

/**
 *
 * @author Allen
 */
public class User {
    private String fullName;
    private String username;
    private String password;
    private String yearAndCourse;

    public User(String fullName, String username, String password, String yearAndCourse) {
        this.fullName = fullName;
        this.username = username;
        this.password = password;
        this.yearAndCourse = yearAndCourse;
    }

    public String getFullName() { 
        return fullName;
    }
    public String getUsername() { 
        return username;
    }
    public String getPassword() { 
        return password;
    }
    public String getYearAndCourse() { 
        return yearAndCourse;
    }
    
    private byte[] photo;   // profile picture data (null = no picture)

    public byte[] getPhoto() { return photo; }
    public void setPhoto(byte[] photo) { this.photo = photo; }
}
