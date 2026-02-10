package repository;

import org.springframework.data.jpa.repository.JpaRepository;

import entity.Orders;

public interface OrderRepository extends JpaRepository<Orders, Long> {

}
