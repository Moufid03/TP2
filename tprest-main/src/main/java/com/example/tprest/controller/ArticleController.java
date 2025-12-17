package com.example.tprest.controller;

import com.example.tprest.domaine.ArticleDTO;
import com.example.tprest.service.IService;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/articles")
public class ArticleController {

    private final IService service;

    public ArticleController(IService service) {
        this.service = service;
    }

    @GetMapping(value = "/all", produces = {MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_JSON_VALUE})
    public List<ArticleDTO> getAll() {
        return service.getAll();
    }

    @GetMapping(value = "/id/{id}")
    public ResponseEntity<Object> getArticleById(@PathVariable("id") Long id) {
        ArticleDTO articleFound = service.getById(id);
        return new ResponseEntity<>(articleFound, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<Object> getArticleByIdUsingParam(@RequestParam("id") Long id) {
        ArticleDTO articleFound = service.getById(id);
        return new ResponseEntity<>(articleFound, HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<Object> createArticle(@Valid @RequestBody ArticleDTO dto) {
        service.create(dto);
        return new ResponseEntity<>("Article is created successfully", HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Object> updateArticle(@PathVariable("id") Long id, @RequestBody ArticleDTO dto) {
        service.update(id, dto);
        return new ResponseEntity<>("Article is updated successfully", HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Object> deleteArticle(@PathVariable("id") Long id) {
        service.deleteById(id);
        return new ResponseEntity<>("Article is deleted successfully", HttpStatus.OK);
    }
}