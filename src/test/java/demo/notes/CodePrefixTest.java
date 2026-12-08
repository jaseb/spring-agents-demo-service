package demo.notes;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CodePrefixTest {

	@Test
	void testPythonPrefix() {
		assertThat(CodePrefix.python().getText()).isEqualTo("```python\n");
	}

}
