package mate.academy.dao;

import mate.academy.model.Order;
import mate.academy.model.User;

public class OrderDao {
    Order add(Order order);

    User getByUser(User user);
}
