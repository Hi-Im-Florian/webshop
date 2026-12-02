package de.szut.webshop.controller;

import de.szut.webshop.dto.ArticleRequest;
import de.szut.webshop.dto.ArticleResponse;
import de.szut.webshop.dto.SupplierResponse;
import de.szut.webshop.mapper.ArticleMapper;
import de.szut.webshop.mapper.SupplierMapper;
import de.szut.webshop.model.Article;
import de.szut.webshop.service.ArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/store/articles")
@RequiredArgsConstructor
public class ArticleController {

    private final ArticleService service;
    private final ArticleMapper mapper;
    private final SupplierMapper supplierMapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ArticleResponse create(@RequestBody @Valid ArticleRequest request) {
        Article article = service.create(mapper.mapRequestToModel(request));
        return mapper.mapModelToResponse(article);
    }

    @GetMapping
    public List<ArticleResponse> readAll() {
        return mapper.mapModelsToResponses(service.readAll());
    }

    @GetMapping("/{id}")
    public ArticleResponse readById(@PathVariable Long id) {
        return mapper.mapModelToResponse(service.readById(id));
    }

    @PutMapping("/{id}")
    public ArticleResponse update(@PathVariable Long id, @RequestBody @Valid ArticleRequest request) {
        Article article = service.update(id, mapper.mapRequestToModel(request));
        return mapper.mapModelToResponse(article);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/{id}/supplier")
    public SupplierResponse readSupplier(@PathVariable Long id) {
        return supplierMapper.mapModelToResponse(service.readSupplierOfArticle(id));
    }
}
