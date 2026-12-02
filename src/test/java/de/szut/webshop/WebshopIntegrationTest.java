package de.szut.webshop;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(properties = "spring.datasource.url=jdbc:h2:mem:testdb")
class WebshopIntegrationTest {

    @Autowired
    private MockMvc mvc;

    private static final String SUPPLIER_JSON = """
            {"name":"ACME","phone":"+49 421 12345","email":"acme@example.com"}""";

    private long createSupplier() throws Exception {
        MvcResult r = mvc.perform(post("/store/suppliers").contentType(MediaType.APPLICATION_JSON).content(SUPPLIER_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name", is("ACME")))
                .andReturn();
        String body = r.getResponse().getContentAsString();
        return Long.parseLong(body.replaceAll(".*\"id\":(\\d+).*", "$1"));
    }

    @Test
    void supplierCrud() throws Exception {
        long id = createSupplier();
        mvc.perform(get("/store/suppliers/" + id)).andExpect(status().isOk()).andExpect(jsonPath("$.email", is("acme@example.com")));
        mvc.perform(put("/store/suppliers/" + id).contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"NewName\",\"email\":\"new@example.com\"}"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.name", is("NewName")));
        mvc.perform(delete("/store/suppliers/" + id)).andExpect(status().isNoContent());
        mvc.perform(get("/store/suppliers/" + id)).andExpect(status().isNotFound())
                .andExpect(jsonPath("$.detail", is("Supplier not found on id = " + id)));
        mvc.perform(delete("/store/suppliers/" + id)).andExpect(status().isNotFound());
    }

    @Test
    void invalidSupplierIsRejectedWithAllFieldErrors() throws Exception {
        mvc.perform(post("/store/suppliers").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"\",\"phone\":\"abc\",\"email\":\"nope\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors", hasSize(3)));
    }

    @Test
    void articlesOfSupplierAndSupplierOfArticle() throws Exception {
        long supplierId = createSupplier();
        MvcResult r = mvc.perform(post("/store/articles").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"designation\":\"Hammer\",\"price\":9.99,\"supplierId\":" + supplierId + "}"))
                .andExpect(status().isCreated())
                .andReturn();
        long articleId = Long.parseLong(r.getResponse().getContentAsString().replaceAll(".*\"id\":(\\d+).*", "$1"));

        mvc.perform(get("/store/suppliers/" + supplierId + "/articles"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].designation", is("Hammer")));
        mvc.perform(get("/store/articles/" + articleId + "/supplier"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is((int) supplierId)));
    }

    @Test
    void invalidArticleAndUnknownSupplier() throws Exception {
        mvc.perform(post("/store/articles").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"designation\":\"x\",\"price\":-1,\"supplierId\":1}"))
                .andExpect(status().isBadRequest());
        mvc.perform(post("/store/articles").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"designation\":\"x\",\"price\":1,\"supplierId\":999999}"))
                .andExpect(status().isNotFound());
    }
}
