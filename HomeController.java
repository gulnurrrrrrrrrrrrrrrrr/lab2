package com.example.demo.controllers;

import com.example.demo.model.Items;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class HomeController {

    private List<Items> itemsList = new ArrayList<>();

    public HomeController() {
        itemsList.add(new Items(1L, "Ноутбук", "Игровой ноутбук с RTX 4060", 350000.0));
        itemsList.add(new Items(2L, "Смартфон", "Флагманский смартфон с OLED-дисплеем", 250000.0));
        itemsList.add(new Items(3L, "Наушники", "Беспроводные наушники с шумоподавлением", 45000.0));
        itemsList.add(new Items(4L, "Смарт-часы", "Фитнес-часы с пульсометром и GPS", 70000.0));
        itemsList.add(new Items(5L, "Планшет", "10-дюймовый планшет для учёбы и фильмов", 120000.0));
        itemsList.add(new Items(6L, "Монитор", "27-дюймовый 2K монитор для работы и игр", 160000.0));
        itemsList.add(new Items(7L, "Клавиатура", "Механическая клавиатура с RGB-подсветкой", 30000.0));
        itemsList.add(new Items(8L, "Мышь", "Игровая мышь с программируемыми кнопками", 15000.0));
        itemsList.add(new Items(9L, "Колонка", "Портативная Bluetooth колонка", 35000.0));
        itemsList.add(new Items(10L, "Телевизор", "55-дюймовый 4K Smart TV", 400000.0));
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("items", itemsList);
        return "index";
    }
}
