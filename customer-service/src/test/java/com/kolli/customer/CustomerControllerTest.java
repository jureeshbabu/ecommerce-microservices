package com.kolli.customer;
import org.junit.jupiter.api.Test; import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest; import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc
class CustomerControllerTest{
 @Autowired MockMvc mvc;
 @Test void createAndGet() throws Exception{
  mvc.perform(post("/api/customers").contentType(MediaType.APPLICATION_JSON)
    .content("{\"name\":\"Asha\",\"email\":\"asha@example.com\",\"city\":\"Hyderabad\"}"))
    .andExpect(status().isCreated()).andExpect(jsonPath("$.city").value("Hyderabad"));
  mvc.perform(get("/api/customers/1")).andExpect(status().isOk()).andExpect(jsonPath("$.name").value("Asha")); }
 @Test void missing404() throws Exception{ mvc.perform(get("/api/customers/999")).andExpect(status().isNotFound()); }
 @Test void invalid400() throws Exception{
  mvc.perform(post("/api/customers").contentType(MediaType.APPLICATION_JSON)
    .content("{\"name\":\"\",\"email\":\"bad\"}")).andExpect(status().isBadRequest()); }
}
