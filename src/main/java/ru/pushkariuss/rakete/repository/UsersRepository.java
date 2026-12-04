package ru.pushkariuss.rakete.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.pushkariuss.rakete.model.Order;
import ru.pushkariuss.rakete.model.OrderStatus;
import ru.pushkariuss.rakete.model.User;

import java.util.UUID;

@Repository
public interface UsersRepository extends JpaRepository<User, Long> {

}
