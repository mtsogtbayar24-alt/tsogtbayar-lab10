package com.buteelt.lab10;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class Lab10ApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void contextLoads() {
	}

	@Test
	void registerShouldCreateUser() throws Exception {
		mockMvc.perform(post("/api/register")
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"username\":\"bat\",\"password\":\"1234\"}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.message").value("User registered successfully"))
				.andExpect(jsonPath("$.username").value("bat"))
				.andExpect(jsonPath("$.role").value("USER"));
	}

	@Test
	void registerShouldRejectDuplicateUsername() throws Exception {
		mockMvc.perform(post("/api/register")
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"username\":\"duplicate\",\"password\":\"1234\"}"))
				.andExpect(status().isOk());

		mockMvc.perform(post("/api/register")
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"username\":\"duplicate\",\"password\":\"1234\"}"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.message").value("Username already exists"));
	}

	@Test
	void loginShouldWorkAfterRegistration() throws Exception {
		mockMvc.perform(post("/api/register")
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"username\":\"loginuser\",\"password\":\"1234\"}"))
				.andExpect(status().isOk());

		mockMvc.perform(post("/api/login")
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"username\":\"loginuser\",\"password\":\"1234\"}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.message").value("Login successful"))
				.andExpect(jsonPath("$.username").value("loginuser"));
	}

	@Test
	void profileShouldRequireAuthentication() throws Exception {
		mockMvc.perform(get("/api/profile"))
				.andExpect(status().isForbidden());
	}

}
