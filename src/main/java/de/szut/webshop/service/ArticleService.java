package de.szut.webshop.service;

import de.szut.webshop.model.Article;
import de.szut.webshop.model.Supplier;
import de.szut.webshop.repository.ArticleRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ArticleService {

    private final String EXCEPTION_MESSAGE = "Article not found on id = ";
    private final ArticleRepository repository;

    public Article create(Article article) {
        return repository.save(article);
    }

    public List<Article> readAll() {
        return repository.findAll();
    }

    public Article readById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(EXCEPTION_MESSAGE + id));
    }

    public void delete(Long id) {
        Article article = readById(id);
        repository.delete(article);
    }

    @Transactional
    public Article update(Long id, Article newData) {
        Article article = readById(id);
        article.setDesignation(newData.getDesignation());
        article.setPrice(newData.getPrice());
        article.setSupplier(newData.getSupplier());
        return article;
    }

    @Transactional(readOnly = true)
    public Supplier readSupplierOfArticle(Long id) {
        Article article = readById(id);
        Supplier supplier = article.getSupplier();
        if (supplier != null) {
            supplier.getName(); // initialize lazy proxy inside the transaction
        }
        return supplier;
    }
}
