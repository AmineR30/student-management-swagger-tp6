package com.example.demo;

import com.example.demo.entities.Student;
import com.example.demo.repositories.StudentRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.text.SimpleDateFormat;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class StudentIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private SimpleDateFormat sdf;
    private int sampleId;

    @BeforeEach
    void setUp() throws Exception {
        studentRepository.deleteAll();
        sdf = new SimpleDateFormat("yyyy-MM-dd");

        Student s1 = studentRepository.save(new Student("LACHGAR", "Mohamed", sdf.parse("1985-09-01")));
        studentRepository.save(new Student("ALAMI", "Sara", sdf.parse("1985-04-12")));
        studentRepository.save(new Student("TAZI", "Omar", sdf.parse("1990-11-20")));
        sampleId = s1.getId();
    }

    @Test
    @DisplayName("1. Intégration POST /students/save & GET /students/all")
    void testSaveAndFindAll() throws Exception {
        Student nouveau = new Student("EL HEZZAM", "Amine", sdf.parse("2003-01-15"));

        mockMvc.perform(post("/students/save")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(nouveau)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nom", is("EL HEZZAM")));

        mockMvc.perform(get("/students/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(4)));
    }

    @Test
    @DisplayName("2. Intégration GET /students/count & GET /students/byYear")
    void testCountAndByYear() throws Exception {
        mockMvc.perform(get("/students/count"))
                .andExpect(status().isOk())
                .andExpect(content().string("3"));

        mockMvc.perform(get("/students/byYear"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    @DisplayName("3. Intégration DELETE /students/delete/{id}")
    void testDeleteEndpoint() throws Exception {
        mockMvc.perform(delete("/students/delete/{id}", sampleId))
                .andExpect(status().isNoContent());

        mockMvc.perform(delete("/students/delete/{id}", 9999))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("4. Vérification de la documentation OpenAPI 3 (/v3/api-docs)")
    void testOpenApiDocsAvailable() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Student Management")))
                .andExpect(content().string(containsString("/students/save")))
                .andExpect(content().string(containsString("/students/byYear")));
    }
}
