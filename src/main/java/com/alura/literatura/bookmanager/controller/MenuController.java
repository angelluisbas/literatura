package com.alura.literatura.bookmanager.controller;



import com.alura.literatura.bookmanager.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class MenuController implements CommandLineRunner {
    @Autowired
    private MenuService menuService;

    @Override
    public void run(String... args) throws Exception {
        menuService.displayMenu();
    }
}