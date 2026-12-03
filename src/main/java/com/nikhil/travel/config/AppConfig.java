package com.nikhil.travel.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.nikhil.travel.ai.service.TravelAdvisor;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;

@Configuration
public class AppConfig {

	@Bean
	@ConditionalOnExpression("'${openai.api.key:}' != ''")
	public TravelAdvisor travelAdvisor(
			@Value("${openai.api.key}") String apiKey,
			@Value("${openai.model:gpt-4o-mini}") String modelName) {
		ChatModel chatModel = OpenAiChatModel.builder()
				.apiKey(apiKey)
				.modelName(modelName)
				.temperature(0.2)
				.build();

		return AiServices.builder(TravelAdvisor.class).chatModel(chatModel).build();
	}

}
