package btvn.it211_ss9_ex1.service;

import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class FlashSaleService {
    private static final Logger logger = LoggerFactory.getLogger(FlashSaleService.class);

    public void applyDiscount(String userId, String code) {
        logger.info("Đang xử lý mã: {} cho user: {}", code, userId);
        try {
            // Giả lập logic
            logger.info("Áp dụng thành công mã: {} cho user: {}", code, userId);
        } catch (Exception e) {
            logger.error("Lỗi khi áp dụng mã: {} cho user: {}", code, userId, e);
        }
    }
}
