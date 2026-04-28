package com.example.demo.Models;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "chats")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Chat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, name = "group_name")
    private String groupName; 

    @ElementCollection 
    @CollectionTable(name = "chat_messages", joinColumns = @JoinColumn(name = "chat_id"))
    @Column(name = "message")
    private List<String> messages; 

    private LocalDateTime timestamp;

    @OneToOne
    @JoinColumn(name = "project_id") 
    private Project project;

  
    private int participants; 

    @CreationTimestamp
    @Column(nullable = false, updatable = false, name = "create_time")
    private LocalDateTime createTime; 

    @UpdateTimestamp
    @Column(name = "update_time")
    private LocalDateTime updateTime; 

}