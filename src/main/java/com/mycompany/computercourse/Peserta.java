package com.mycompany.computercourse;

import java.io.Serializable;

public class Peserta implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String id;
    private String nama;
    private String email;
    
    public Peserta(String id, String nama) {
        this(id, nama, "-");
    }
    
    public Peserta(String id, String nama, String email) {
        this.id = id;
        this.nama = nama;
        this.email = email;
    }
    
    public String getId() { return id; }
    public String getNama() { return nama;}
    public String getEmail() { return (email ==null || email.isBlank()) ? "-" : email; }
}
