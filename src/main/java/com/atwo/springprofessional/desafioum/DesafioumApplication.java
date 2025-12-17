package com.atwo.springprofessional.desafioum;

import com.atwo.springprofessional.desafioum.entities.Order;
import com.atwo.springprofessional.desafioum.services.*;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DesafioumApplication implements CommandLineRunner {

	private OrderService OrderService;

	public DesafioumApplication(com.atwo.springprofessional.desafioum.services.OrderService orderService) {
		OrderService = orderService;
	}

	public static void main(String[] args) {
		SpringApplication.run(DesafioumApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Order order1 = new Order(1034, 150.00, 20.00);
		Order order2 = new Order(2282, 800.00, 10.00);
		Order order3 = new Order(1309, 95.90, 0.00);

		// trocar atribuiçao de mainOrder por alguma order acima
		Order mainOrder = order1;
		double mainOrderTotalValue = this.OrderService.total(mainOrder);

		System.out.println("Pedido código " + mainOrder.getCode());
		System.out.println(String.format("Valor total: R$ %.2f", mainOrderTotalValue));
	}

}
