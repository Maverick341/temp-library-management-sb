package com.library.entities;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "books")
@AttributeOverride(name = "effectiveDate", column = @Column(name = "published_date", nullable = false))
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
@ToString
public class Book extends BaseEntity{

    @NonNull
    @Column(nullable = false, length = 100)
    private String title;

    @NonNull
    @Column(nullable = false, length = 50)
    private String author;
    
    @NonNull
    @Column(nullable = false, length = 50)
    private Double price;

    @NonNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private Category category;
    
    @NonNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 25)
    private Status status;
    
   
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name="publisher_id",nullable = false)
	private Publisher publisher;
    
}