package com.vladislav.rental.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "audit_log")
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    private String method;

    private String path;

    @Column(length = 2000)
    private String params;

    private LocalDateTime whenCreated;

    public AuditLog() {}

    public AuditLog(String username, String method, String path, String params) {
        this.username = username;
        this.method = method;
        this.path = path;
        this.params = params;
        this.whenCreated = LocalDateTime.now();
    }

    // геттеры/сеттеры
    public Long getId() { return id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }
    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }
    public String getParams() { return params; }
    public void setParams(String params) { this.params = params; }
    public LocalDateTime getWhenCreated() { return whenCreated; }
    public void setWhenCreated(LocalDateTime whenCreated) { this.whenCreated = whenCreated; }
}
