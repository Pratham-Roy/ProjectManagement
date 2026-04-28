package com.example.demo.Models;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "clients") 
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id; 

    @OneToOne(mappedBy = "client")
    private User user;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING) 
    private Usertype type;

    @OneToMany(mappedBy = "client")
    private List<Project> projects;
  

    @CreationTimestamp 
    @Column(nullable = false, updatable = false, name = "create_time")
    private LocalDateTime createTime; 

    @UpdateTimestamp 
    @Column(name = "update_time")
    private LocalDateTime updateTime; 

}