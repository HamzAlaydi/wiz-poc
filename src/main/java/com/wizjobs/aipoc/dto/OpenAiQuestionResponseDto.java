package com.wizjobs.aipoc.dto;

import lombok.Builder;
import lombok.Value;

import java.util.List;
import java.util.Map;

@Value
@Builder(toBuilder = true)
public class OpenAiQuestionResponseDto {

	String id;
	String object;
	Long created_at;
	String status;
	Boolean background;
	Object error;
	Object incomplete_details;
	Object instructions;
	Integer max_output_tokens;
	Integer max_tool_calls;
	String model;
	List<Output> output;
	Boolean parallel_tool_calls;
	String previous_response_id;
	String prompt_cache_key;
	Reasoning reasoning;
	String safety_identifier;
	String service_tier;
	Boolean store;
	Double temperature;
	TextBlock text;
	String tool_choice;
	List<Object> tools;
	Double top_logprobs;
	Double top_p;
	String truncation;
	Usage usage;
	String user;
	Map<String, Object> metadata;

	@Value
	@Builder(toBuilder = true)
	public static class Output {

		String id;
		String type;
		String status;
		List<Content> content;
		String role;
	}

	@Value
	@Builder(toBuilder = true)
	public static class Content {

		String type;
		List<Object> annotations;
		List<Object> logprobs;
		String text;
	}

	@Value
	@Builder(toBuilder = true)
	public static class Reasoning {

		String effort;
		String summary;
	}

	@Value
	@Builder(toBuilder = true)
	public static class TextBlock {

		Format format;
		String verbosity;
	}

	@Value
	@Builder(toBuilder = true)
	public static class Format {

		String type;
	}

	@Value
	@Builder(toBuilder = true)
	public static class Usage {

		Integer input_tokens;
		InputTokensDetails input_tokens_details;
		Integer output_tokens;
		OutputTokensDetails output_tokens_details;
		Integer total_tokens;
	}

	@Value
	@Builder(toBuilder = true)
	public static class InputTokensDetails {

		Integer cached_tokens;
	}

	@Value
	@Builder(toBuilder = true)
	public static class OutputTokensDetails {

		Integer reasoning_tokens;
	}
}