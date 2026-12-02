package de.szut.webshop.controller;

import de.szut.webshop.dto.ArticleResponse;
import de.szut.webshop.dto.SupplierRequest;
import de.szut.webshop.dto.SupplierResponse;
import de.szut.webshop.mapper.ArticleMapper;
import de.szut.webshop.mapper.SupplierMapper;
import de.szut.webshop.model.Supplier;
import de.szut.webshop.service.SupplierService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/store/suppliers")
@RequiredArgsConstructor
public class SupplierController {

    private final SupplierService service;
    private final SupplierMapper mapper;
    private final ArticleMapper articleMapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SupplierResponse create(@RequestBody @Valid SupplierRequest request) {
        Supplier supplier = service.create(mapper.mapRequestToModel(request));
        return mapper.mapModelToResponse(supplier);
    }

    @GetMapping
    public List<SupplierResponse> readAll() {
        return mapper.mapModelsToResponses(service.readAll());
    }

    @GetMapping("/{id}")
    public SupplierResponse readById(@PathVariable Long id) {
        return mapper.mapModelToResponse(service.readById(id));
    }

    @PutMapping("/{id}")
    public SupplierResponse update(@PathVariable Long id, @RequestBody @Valid SupplierRequest request) {
        Supplier supplier = service.update(id, mapper.mapRequestToModel(request));
        return mapper.mapModelToResponse(supplier);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/{id}/articles")
    public List<ArticleResponse> readArticles(@PathVariable Long id) {
        return articleMapper.mapModelsToResponses(service.readArticlesOfSupplier(id));
    }
}
