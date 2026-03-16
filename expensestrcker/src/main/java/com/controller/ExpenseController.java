package com.controller;

import com.model.Expenses;
import com.service.ExpenseService;
import jakarta.validation.Valid;
import org.sprigframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ExpenseController {
    @Autowired
    private ExpenseService service;

    @GetMapping("/")
    public String showform(Model model){
        model.addAttribute("expense",new Expenses())
        return "expenses-form";
    }

    @PostMapping("/saveExpenses")
    public String saveExpenses(@Valid Expenses expenses){
        service.saveExpense(Expense)
        return " redirect:/list";
    }

    @GetMapping("/list")
    public String listExpenses(Model model){
        model.addAttribute("expenses", service.getAllExpensees())
        return "expenses";
    }

    @GetMapping("/delete/{id}")
    public String deleteExpense(@PathVariable Long id) {
        service.deleteExpense(id);
        return " redirect:/list";
    }
}