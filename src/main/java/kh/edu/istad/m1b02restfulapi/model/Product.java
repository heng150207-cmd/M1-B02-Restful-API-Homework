package kh.edu.istad.m1b02restfulapi.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "m1_products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @Column(nullable = false,length = 30)
    private String code;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(nullable = false)
    public Integer qty;

    @Column(nullable = false)
    public BigDecimal price;

    @Column(nullable = false)
    public Boolean isAvailable;

    @ManyToOne
    private Category category;
}
