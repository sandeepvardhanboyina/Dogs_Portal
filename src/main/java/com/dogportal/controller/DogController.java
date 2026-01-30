package com.dogportal.controller;

import com.dogportal.model.Dog;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class DogController {

    @GetMapping("/")
    public String index(Model model) {
        List<Dog> dogs = new ArrayList<>();
        
        dogs.add(new Dog("German Shepherd", 
            "https://images.unsplash.com/photo-1589941013453-ec89f33b5e95?q=80&w=600&auto=format&fit=crop", 
            "A versatile working dog, known for its intelligence, loyalty, and courage. Excellent for search and rescue."));
            
        dogs.add(new Dog("Husky", 
            "https://images.unsplash.com/photo-1560743641-691c7705d933?q=80&w=600&auto=format&fit=crop", 
            "A beautiful sled dog with a thick double coat and blue or multi-colored eyes. Known for being energetic and friendly."));
            
        dogs.add(new Dog("Bernese Mountain Dog", 
            "https://images.unsplash.com/photo-1554693190-b8dd78243ea8?q=80&w=600&auto=format&fit=crop", 
            "A large, tri-colored Swiss working dog. Gentle, calm, and strong, historically used for drafting and droving."));

        model.addAttribute("dogs", dogs);
        return "index";
    }
}
