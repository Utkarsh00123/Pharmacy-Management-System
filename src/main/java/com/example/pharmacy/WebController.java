package com.example.pharmacy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;
import java.util.List;

@Controller
public class WebController {

    @Autowired
    private MedicineRepository medicineRepository;

    @Autowired
    private OrderRepository orderRepository;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/")
    public String dashboard(Model model, Principal principal) {
        List<Medicine> medicines = medicineRepository.findAll();
        model.addAttribute("medicines", medicines);
        model.addAttribute("username", principal != null ? principal.getName() : "User");
        return "dashboard";
    }

    @GetMapping("/order/{id}")
    public String orderPage(@PathVariable Long id, Model model) {
        Medicine medicine = medicineRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid medicine Id:" + id));
        model.addAttribute("medicine", medicine);
        return "order";
    }

    @PostMapping("/order")
    public String placeOrder(@RequestParam Long medicineId, @RequestParam Integer quantity, Principal principal) {
        Medicine medicine = medicineRepository.findById(medicineId).orElseThrow(() -> new IllegalArgumentException("Invalid medicine Id:" + medicineId));
        
        if (medicine.getStock() >= quantity) {
            medicine.setStock(medicine.getStock() - quantity);
            medicineRepository.save(medicine);

            PharmacyOrder order = new PharmacyOrder();
            order.setMedicine(medicine);
            order.setQuantity(quantity);
            order.setCustomerName(principal.getName());
            orderRepository.save(order);
        }
        
        return "redirect:/orders";
    }

    @GetMapping("/orders")
    public String myOrders(Model model, Principal principal) {
        List<PharmacyOrder> orders = orderRepository.findAll();
        model.addAttribute("orders", orders);
        return "orders";
    }
}
