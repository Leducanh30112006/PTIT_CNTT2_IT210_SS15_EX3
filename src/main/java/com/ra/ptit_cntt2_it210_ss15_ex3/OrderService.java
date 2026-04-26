package com.ra.ptit_cntt2_it210_ss15_ex3;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    public Page<Order> getOrderHistory(Long userId, String status, int page, int size, String sortBy, String direction) {

        List<String> validFields = Arrays.asList("createdAt", "totalAmount", "status");
        if (!validFields.contains(sortBy)) {
            sortBy = "createdAt";
        }

        Sort sort = direction.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();


        if (page < 0) page = 0;

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Order> result;
        if (status == null || status.equalsIgnoreCase("ALL")) {
            result = orderRepository.findByUserId(userId, pageable);
        } else {
            result = orderRepository.findByUserIdAndStatus(userId, status, pageable);
        }

        if (page >= result.getTotalPages() && result.getTotalPages() > 0) {

            pageable = PageRequest.of(result.getTotalPages() - 1, size, sort);
            return orderRepository.findByUserIdAndStatus(userId, status, pageable);
        }

        return result;
    }
}