package com.atwo.springprofessional.desafioum.services;

import org.springframework.stereotype.Service;

import com.atwo.springprofessional.desafioum.entities.Order;

@Service
public class ShippingService {

    public double shipment(Order order) {
        if (order.getBasic() < 100)
            return 20.0;
        if (order.getBasic() < 200)
            return 12.0;
        return 0.0;
    }

}
