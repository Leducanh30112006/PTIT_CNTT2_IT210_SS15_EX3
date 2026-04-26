package com.ra.ptit_cntt2_it210_ss15_ex3;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @GetMapping
    public String viewOrderHistory(
            @RequestParam(defaultValue = "ALL") String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction,
            Model model) {


        Long userId = 1L;


        Page<Order> orderPage = orderService.getOrderHistory(userId, status, page, 10, sortBy, direction);

        model.addAttribute("orderPage", orderPage);
        model.addAttribute("currentStatus", status);
        model.addAttribute("currentSort", sortBy);

        return "order-history";
    }
}