package com.springboot.coffee;

import jakarta.annotation.PostConstruct;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.Map;

@Controller
@ResponseBody
@RequestMapping("/v1/coffees")
public class CoffeeController {
    private final Map<Long, Map<String, Object>> coffees = new HashMap<>();

    @PostConstruct
    public void init() {
        Map<String, Object> coffee1 = new HashMap<>();
        long coffeeId = 1L;
        coffee1.put("coffeeId", coffeeId);
        coffee1.put("korName", "바닐라 라떼");
        coffee1.put("engName", "Vanilla Latte");
        coffee1.put("price", 4500);

        coffees.put(coffeeId, coffee1);
    }

    // 1. 커피 정보 수정: PATCH /v1/coffees/1 (Body: x-www-form-urlencoded, korName=바닐라 빈 라떼, price=5000)
    @PatchMapping("/{coffee-id}")
    public ResponseEntity<Map<String, Object>> patchCoffee(@PathVariable("coffee-id") long coffeeId,
                                                           @RequestParam("korName") String korName,
                                                           @RequestParam("price") int price) {
        Map<String, Object> coffee = coffees.get(coffeeId);
        coffee.put("korName", korName);
        coffee.put("price", price);
        return ResponseEntity.ok(coffee); // 200 OK + 커피 정보(JSON)
    }

    // 2. 커피 정보 삭제: DELETE /v1/coffees/1
    @DeleteMapping("/{coffee-id}")
    public ResponseEntity<Void> deleteCoffee(@PathVariable("coffee-id") long coffeeId) {
        coffees.remove(coffeeId);
        return ResponseEntity.noContent().build(); // 204 No Content, 본문 없음
    }
}
