package com.example.junitAndMokitoExample1;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;


@WebMvcTest(DemoController.class)
public class JunitAndMokitoExample1ApplicationTestUsingMockMvc {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testHelloWorld() throws Exception {
        MvcResult result = mockMvc.perform(get("/HelloWorld")).andReturn();
        assertEquals("Hello World", result.getResponse().getContentAsString());
    }
}
