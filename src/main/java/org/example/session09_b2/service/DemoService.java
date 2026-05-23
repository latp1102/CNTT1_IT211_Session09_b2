package org.example.session09_b2.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DemoService {
    private static final Logger logger = LoggerFactory.getLogger(DemoService.class);
    public void applyDiscount(String userId, String code){
        if(code.equals("VIP")){
            logger.info("Áp dụng thành công cho user: {}", userId);
        } else if (code.equals("EXPIRED")) {
            logger.warn("Mã giảm giá hết hạn cho user: {}", userId);
        } else {
            logger.error("Lỗi mất kết nối data: {}", code);

        }
    }
}
