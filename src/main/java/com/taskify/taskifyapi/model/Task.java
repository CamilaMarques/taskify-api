package com.taskify.taskifyapi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O título não pode estar em branco")
    @Size(min = 3, max = 100, message = "O título deve ter entre 3 e 100 caracteres")
    @Column(nullable = false, length = 100)
    private String title;

    @Size(max = 255, message = "A descrição pode ter no máximo 255 caracteres")
    @Column(length = 255)
    private String description;

    @Column(nullable = false)
    private Boolean completed = false; // Começa como não concluída por padrão

    @Column(nullable = false)
    private String priority = "MEDIUM"; // LOW, MEDIUM, HIGH

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;
}
