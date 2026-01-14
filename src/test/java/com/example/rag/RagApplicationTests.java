package com.example.rag;

import com.example.rag.rag.DocumentLoader;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
class RagApplicationTests {

	@Autowired
	private DocumentLoader documentLoader;

	@Test
	void contextLoads() {
	}

	@Test
	void testDocumentLoader() {
		List<String> documents = documentLoader.loadDocuments();
		assertThat(documents).isNotEmpty();
		assertThat(documents.get(0)).contains("Київ");
	}

}
