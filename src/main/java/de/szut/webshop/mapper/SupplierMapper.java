package de.szut.webshop.mapper;

import de.szut.webshop.dto.SupplierRequest;
import de.szut.webshop.dto.SupplierResponse;
import de.szut.webshop.model.Supplier;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SupplierMapper {

    public Supplier mapRequestToModel(SupplierRequest request) {
        Supplier supplier = new Supplier();
        supplier.setName(request.getName());
        supplier.setPhone(request.getPhone());
        supplier.setEmail(request.getEmail());
        return supplier;
    }

    public SupplierResponse mapModelToResponse(Supplier supplier) {
        return new SupplierResponse(supplier.getId(), supplier.getName(), supplier.getPhone(), supplier.getEmail());
    }

    public List<SupplierResponse> mapModelsToResponses(List<Supplier> suppliers) {
        return suppliers.stream().map(this::mapModelToResponse).toList();
    }
}
