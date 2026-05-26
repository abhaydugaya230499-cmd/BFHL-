package com.bajaj.bfhl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.bajaj.bfhl.dto.BfhlRequestDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Collections;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class BfhlControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testPostBfhlSuccess() throws Exception {
        BfhlRequestDto requestDto = new BfhlRequestDto(Arrays.asList("A", "1", "334", "4", "p", "Q", "$"));

        mockMvc.perform(post("/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.is_success", is(true)))
                .andExpect(jsonPath("$.user_id", is("abhay_dugaya_01052004")))
                .andExpect(jsonPath("$.email", is("abhaydugaya230499@acropolis.in")))
                .andExpect(jsonPath("$.roll_number", is("0827CI231003")))
                .andExpect(jsonPath("$.even_numbers", containsInAnyOrder("334", "4")))
                .andExpect(jsonPath("$.odd_numbers", containsInAnyOrder("1")))
                .andExpect(jsonPath("$.alphabets", containsInAnyOrder("A", "P", "Q")))
                .andExpect(jsonPath("$.special_characters", containsInAnyOrder("$")))
                .andExpect(jsonPath("$.sum_of_numbers", is(339)))
                // Original alphabets: ["A", "p", "Q"]
                // Reversed: ["Q", "p", "A"]
                // Concatenated: "QpA"
                // Alternating Caps (starts with upper): Q p A -> "QpA"
                .andExpect(jsonPath("$.reversed_alternating_caps_alphabets", is("QpA")));
    }

    @Test
    public void testPostBfhlEmptyData() throws Exception {
        BfhlRequestDto requestDto = new BfhlRequestDto(Collections.emptyList());

        mockMvc.perform(post("/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.is_success", is(true)))
                .andExpect(jsonPath("$.sum_of_numbers", is(0)))
                .andExpect(jsonPath("$.even_numbers", hasSize(0)))
                .andExpect(jsonPath("$.odd_numbers", hasSize(0)))
                .andExpect(jsonPath("$.alphabets", hasSize(0)))
                .andExpect(jsonPath("$.special_characters", hasSize(0)))
                .andExpect(jsonPath("$.reversed_alternating_caps_alphabets", is("")));
    }

    @Test
    public void testPostBfhlBadRequest() throws Exception {
        mockMvc.perform(post("/bfhl")
                .contentType(MediaType.APPLICATION_JSON)
                .content(""))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.is_success", is(false)));
    }

    @Test
    public void testGetBfhl() throws Exception {
        mockMvc.perform(get("/bfhl"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.operation_code", is(1)));
    }
}
