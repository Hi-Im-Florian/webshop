package de.szut.webshop.mapper;

import de.szut.webshop.dto.ArticleRequest;
import de.szut.webshop.dto.ArticleResponse;
import de.szut.webshop.model.Article;
import de.szut.webshop.service.SupplierService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ArticleMapper {

    private final SupplierService supplierService;

    public Article mapRequestToModel(ArticleRequest request) {
        Article article = new Article();
        article.setDesignation(request.getDesignation());
        article.setPrice(request.getPrice());
        article.setSupplier(supplierService.readById(request.getSupplierId()));
        return article;
    }

    public ArticleResponse mapModelToResponse(Article article) {
        return new ArticleResponse(article.getId(), article.getDesignation(), article.getPrice());
    }

    public List<ArticleResponse> mapModelsToResponses(List<Article> articles) {
        return articles.stream().map(this::mapModelToResponse).toList();
    }
}
