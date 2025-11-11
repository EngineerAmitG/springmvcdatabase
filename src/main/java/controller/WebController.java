package controller;

import entity.Food;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.ResponseBody;
import repository.FoodRepository;

import javax.validation.Valid;

@Controller
public class WebController {
    @Autowired
    FoodRepository foodRepository;

    @GetMapping("/register")
    public String register() {
        return "register";
    }

  //  @ResponseBody
    @GetMapping("/test")
    public String test(@ModelAttribute @Valid Food food, BindingResult bindingResult) {
        if (bindingResult.hasErrors() != true) {
            foodRepository.save(food);
            return "success";
        }
        return "failure";
    }
}
