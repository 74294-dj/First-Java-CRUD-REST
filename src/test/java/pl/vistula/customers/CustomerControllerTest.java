package pl.vistula.customers;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class CustomerControllerTest {

    @Autowired MockMvc mvc;
    @Autowired CustomerRepository repository;

    Long johnId;

    @BeforeEach
    void setUp() {
        repository.deleteAll();
        johnId = repository.save(new Customer("John", "Smith", "john@example.com")).getId();
        repository.save(new Customer("Anna", "Kowalska", "anna@example.com"));
    }

    @Test
    void getAllReturns200() throws Exception {
        mvc.perform(get("/api/customers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    void filterByName() throws Exception {
        mvc.perform(get("/api/customers").param("name", "john"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].firstName", is("John")));
    }

    @Test
    void getByIdReturns200() throws Exception {
        mvc.perform(get("/api/customers/" + johnId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email", is("john@example.com")));
    }

    @Test
    void getMissingReturns404() throws Exception {
        mvc.perform(get("/api/customers/99999")).andExpect(status().isNotFound());
    }

    @Test
    void createReturns201() throws Exception {
        mvc.perform(post("/api/customers").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"firstName\":\"Eve\",\"lastName\":\"Adams\",\"email\":\"eve@example.com\"}"))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.id").exists());
    }

    @Test
    void createInvalidReturns400() throws Exception {
        mvc.perform(post("/api/customers").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"firstName\":\"\",\"lastName\":\"X\",\"email\":\"not-an-email\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void createMalformedJsonReturns400() throws Exception {
        mvc.perform(post("/api/customers").contentType(MediaType.APPLICATION_JSON).content("{oops"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void updateReturns200() throws Exception {
        mvc.perform(put("/api/customers/" + johnId).contentType(MediaType.APPLICATION_JSON)
                        .content("{\"firstName\":\"Jonathan\",\"lastName\":\"Smith\",\"email\":\"j@example.com\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName", is("Jonathan")));
    }

    @Test
    void updateMissingReturns404() throws Exception {
        mvc.perform(put("/api/customers/99999").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"firstName\":\"A\",\"lastName\":\"B\",\"email\":\"a@b.com\"}"))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteReturns204ThenGetIs404() throws Exception {
        mvc.perform(delete("/api/customers/" + johnId)).andExpect(status().isNoContent());
        mvc.perform(get("/api/customers/" + johnId)).andExpect(status().isNotFound());
    }

    @Test
    void deleteMissingReturns404() throws Exception {
        mvc.perform(delete("/api/customers/99999")).andExpect(status().isNotFound());
    }

    @Test
    void infoEndpointIsPublic() throws Exception {
        mvc.perform(get("/api/info"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentId").exists())
                .andExpect(jsonPath("$.applicationName", is("First-Java-CRUD-REST")))
                .andExpect(jsonPath("$.version", is("1.0.0")));
    }
}
