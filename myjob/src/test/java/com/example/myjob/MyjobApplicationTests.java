package com.example.myjob;

import com.example.myjob.entity.Job;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import java.time.LocalDate;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false) // 🔥 IMPORTANT
@TestMethodOrder(OrderAnnotation.class)
class MyjobApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	private ObjectMapper objectMapper;

	@Autowired
	void setup(ObjectMapper objectMapper) {
		objectMapper.findAndRegisterModules();
		this.objectMapper = objectMapper;
	}

	@Test
	@Order(1)
	void contextLoads() {}

	@Test
	@Order(2)
	void createJobTest() throws Exception {
		Job job = new Job(
				"Google",
				"Software Engineer",
				"Bangalore",
				"Applied",
				LocalDate.now()
		);

		mockMvc.perform(post("/api/jobs")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(job)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.companyName").value("Google"));
	}

	@Test
	@Order(3)
	void getAllJobsTest() throws Exception {
		mockMvc.perform(get("/api/jobs"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$").isArray());
	}

	@Test
	@Order(4)
	void getJobByIdTest() throws Exception {
		mockMvc.perform(get("/api/jobs/1"))
				.andExpect(status().isOk());
	}

	@Test
	@Order(5)
	void updateJobTest() throws Exception {
		Job updatedJob = new Job(
				"Google",
				"Senior Software Engineer",
				"Hyderabad",
				"Interview",
				LocalDate.now()
		);

		mockMvc.perform(put("/api/jobs/1")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(updatedJob)))
				.andExpect(status().isOk());
	}

	@Test
	@Order(6)
	void patchJobTest() throws Exception {
		String patchJson = "{ \"status\": \"Offer Received\" }";

		mockMvc.perform(patch("/api/jobs/1")
						.contentType(MediaType.APPLICATION_JSON)
						.content(patchJson))
				.andExpect(status().isOk());
	}

	@Test
	@Order(7)
	void deleteJobTest() throws Exception {
		mockMvc.perform(delete("/api/jobs/1"))
				.andExpect(status().isOk());
	}

	@Test
	@Order(8)
	void actuatorHealthTest() throws Exception {
		mockMvc.perform(get("/actuator/health"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.status").value("UP"));
	}
	@Test
	@Order(11)
	void getJobNotFoundTest() throws Exception {
		mockMvc.perform(get("/api/jobs/999"))
				.andExpect(status().isNotFound())
				.andExpect(content().string(
						org.hamcrest.Matchers.containsString("Job not found")
				));
	}
	@Test
	@Order(12)
	void updateJobNotFoundTest() throws Exception {
		Job job = new Job(
				"Amazon",
				"SDE",
				"Noida",
				"Applied",
				LocalDate.now()
		);

		mockMvc.perform(put("/api/jobs/999")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(job)))
				.andExpect(status().isNotFound())
				.andExpect(content().string(
						org.hamcrest.Matchers.containsString("Job not found")
				));
	}
	@Test
	@Order(13)
	void deleteJobNotFoundTest() throws Exception {
		mockMvc.perform(delete("/api/jobs/999"))
				.andExpect(status().isNotFound())
				.andExpect(content().string(
						org.hamcrest.Matchers.containsString("Job not found")
				));
	}
}