package com.library.entities;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "publishers")
@AttributeOverride(name = "effectiveDate", column = @Column(name = "established_date", nullable = false))
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
@ToString
public class Publisher extends BaseEntity {
	

	@NonNull
	@Column(length = 25, unique = true)
	private String name;
	
	@NonNull
	@Column(length = 35, unique = true)
	private String email;

	@NonNull
	private String country;

	@NonNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private PublisherType publisherType;
}
