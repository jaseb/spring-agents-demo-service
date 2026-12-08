package demo.notes;

import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.deepseek.DeepSeekAssistantMessage;

class CodePrefix {

	/**
	 * The start of an answer that the model must continue: a Python code block.
	 */
	static Message python() {
		return DeepSeekAssistantMessage.prefixAssistantMessage("```python\n");
	}

}
