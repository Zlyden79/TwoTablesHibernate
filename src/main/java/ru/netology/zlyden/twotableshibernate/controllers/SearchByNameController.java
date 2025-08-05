package ru.netology.zlyden.twotableshibernate.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.zlyden.twotableshibernate.services.SearchService;

import java.util.List;

@RestController
@RequestMapping("/products/fetch-product")
public class SearchByNameController {
    private final SearchService  searchService;

    @Autowired
    public SearchByNameController(SearchService searchService) {
        this.searchService = searchService;
    }

    @GetMapping
    public List<String> searchByName(@RequestParam String name){
        return  searchService.getProductNames(name);
    }
}
