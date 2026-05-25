package btvn.it211_ss9_ex1.controller;

import btvn.it211_ss9_ex1.service.FlashSaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/flash-sale")
public class FlashSaleController {

    @Autowired
    private FlashSaleService flashSaleService;

    @PostMapping("/apply")
    public String applyDiscountAPI(@RequestParam String userId, @RequestParam String code) {
        flashSaleService.applyDiscount(userId, code);
        return "Yêu cầu đã được gửi. Hãy check log trong console của IntelliJ!";
    }
}