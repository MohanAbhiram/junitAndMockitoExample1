package com.example.junitAndMokitoExample1;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class JunitAndMokitoExample1ApplicationPlainUnitTest {

	@InjectMocks
	DemoController demoController;
	@Test
	void helloWorldTest() {
		assertEquals("Hello World",demoController.helloWorld());
	}

}
