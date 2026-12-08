package demo.notes;

import java.util.Map;

import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.deepseek.DeepSeekChatModel;

class CodePrefix {

	/**
	 * The start of an answer that the model must continue: a Python code block.
	 */
	static Message python() {
		return AssistantMessage.builder()
			.content("```python\n")
			.properties(Map.of(DeepSeekChatModel.PREFIX_METADATA_KEY, true))
			.build();
	}

}
