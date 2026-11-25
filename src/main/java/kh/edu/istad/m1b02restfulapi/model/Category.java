package kh.edu.istad.m1b02restfulapi.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "m1_categories")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true ,nullable = false, length = 50)
    private String name;

    @Column(nullable = false, length = 12)
    private String icon;

    @ManyToOne
    private Product product;
}
