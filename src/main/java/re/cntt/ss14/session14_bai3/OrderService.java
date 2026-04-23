package re.cntt.ss14.session14_bai3;

import jakarta.persistence.criteria.Order;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Transactional
    public void buyProduct(Long productId, Long userId) {
        try {
            Product product = productRepository.findById(productId)
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            if (product.getStock() <= 0) {
                throw new RuntimeException("Hết hàng");
            }
            product.setStock(product.getStock() - 1);
            productRepository.save(product);
            Order order = new Order();
            order.setUserId(userId);
            order.setProductId(productId);

            orderRepository.save(order);

        } catch (ObjectOptimisticLockingFailureException e) {
            throw new RuntimeException("Hệ thống đang bận, vui lòng thử lại sau");
        }
    }
}
