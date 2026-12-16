package io.github.zhenj579.cat_journal.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "cats")
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CatEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private LocalDate birthday;
}
