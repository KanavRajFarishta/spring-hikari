package com.krf.project.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Table5 {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String data;

    public Table5() {}
    public Table5(String data) { this.data = data; }

    public Long getId() { return id; }
    public String getData() { return data; }
    public void setData(String data) { this.data = data; }
}
