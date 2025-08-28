package com.example.cw.controller;

import com.example.cw.model.Customer;
import com.example.cw.service.CustomerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CustomerViewController {

    private final CustomerService customerService;

    public CustomerViewController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/customers")
    public String getAllCustomers(Model model) {
        model.addAttribute("customers", customerService.findAll());
        return "customers"; // це повертає шаблон customers.html
    }

    // Метод для відображення форми створення нового клієнта
    @GetMapping("/customers/new")
    public String showCreateForm(Model model) {
        model.addAttribute("customer", new Customer());
        return "customer-form"; // сторінка для створення нового клієнта
    }

    // Метод для збереження нового клієнта
    @PostMapping("/customers")
    public String createCustomer(@ModelAttribute Customer customer) {
        customerService.save(customer);
        return "redirect:/customers"; // після створення перенаправляє на список клієнтів
    }

    // Метод для відображення форми редагування існуючого клієнта
    @GetMapping("/customers/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Customer customer = customerService.findById(id);
        model.addAttribute("customer", customer);
        return "customer-form"; // форма для редагування клієнта
    }

    // Метод для оновлення клієнта
    @PostMapping("/customers/{id}")
    public String updateCustomer(@PathVariable Long id, @ModelAttribute Customer customer) {
        customer.setId(id);
        customerService.save(customer);
        return "redirect:/customers"; // після редагування перенаправляє на список клієнтів
    }

    // Метод для видалення клієнта
    @GetMapping("/customers/delete/{id}")
    public String deleteCustomer(@PathVariable Long id) {
        customerService.delete(id);
        return "redirect:/customers"; // після видалення перенаправляє на список клієнтів
    }
}
