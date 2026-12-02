package de.szut.webshop.service;

import de.szut.webshop.model.Article;
import de.szut.webshop.model.Supplier;
import de.szut.webshop.repository.SupplierRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SupplierService {

    private final String EXCEPTION_MESSAGE = "Supplier not found on id = ";
    private final SupplierRepository repository;

    public Supplier create(Supplier supplier) {
        return repository.save(supplier);
    }

    public List<Supplier> readAll() {
        return repository.findAll();
    }

    public Supplier readById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(EXCEPTION_MESSAGE + id));
    }

    public void delete(Long id) {
        Supplier supplier = readById(id);
        repository.delete(supplier);
    }

    @Transactional
    public Supplier update(Long id, Supplier newData) {
        Supplier supplier = readById(id);
        supplier.setName(newData.getName());
        supplier.setPhone(newData.getPhone());
        supplier.setEmail(newData.getEmail());
        return supplier;
    }

    @Transactional(readOnly = true)
    public List<Article> readArticlesOfSupplier(Long id) {
        Supplier supplier = readById(id);
        return List.copyOf(supplier.getArticles());
    }
}
