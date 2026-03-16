package com.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "expenses")
public class Expense {
    @Id
    @GenerateValue(Strategy = GenerationType.IDENTITY)
    private Long Id;

    @NotBlank(message = "Title is Required")
    @Size(max = 100)
    private String title;

    @NotNull(message = "Amount required")
    @Positive(message = "amount must be greater than 100")
    private Double amount;

    @NotBlank(message = "Category required")
    Size(max = 50)

    private String category;

    private String description;

    @NotNull(message= "date is required")
    private LocalDate expense_date

    public expense(){}

    public Long getId() {
        return id;
    }

    public String getTitle(){return title}

    public Double getAmount(){return amount}

    public String getCategory(){return category}

    public String getDescription(){return description}

    public LocalDate getDate(){return date}

    public void setId(Long id){
        this.id = id
    }

    public void setTtile(String title){
        this.title = title
    }

    public void setAmount(Double amount){
        this.amount = amount
    }

    public void setCategory(String category){
        this.category = category
    }

    public void setDescription(String description){
        this.description = description
    }

    public void setDate(LocalDate date){
        this.date = date
    }

}