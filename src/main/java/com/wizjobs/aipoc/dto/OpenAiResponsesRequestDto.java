package com.wizjobs.aipoc.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Singular;
import lombok.Value;

import java.util.List;

@Value
@Builder
public class OpenAiResponsesRequestDto {

	String model;
	/**
	 * This maps to the JSON "input" array in the request.
	 * Each item is a message with role + content[].
	 */
	@Singular("contentItem")
	List<Message> input;

	@Value
	@Builder
	public static class Message {

		String role;

		@Singular("contentItem")   // 👈 tell Lombok the singular
		List<Content> content;
	}

	/**
	 * A flexible content item. Only one of (fileId | text) should be non-null
	 * depending on the "type".
	 * <p>
	 * type = "input_file"  -> provide fileId (serialized as "file_id")
	 * type = "input_text"  -> provide text
	 */
	@Value
	@Builder(toBuilder = true)
	@JsonInclude(JsonInclude.Include.NON_NULL)
	public static class Content {
		String type;
		@JsonProperty("file_id")
		String fileId;
		String text;

		// ---- Convenience factories ----
		public static Content inputFile(String fileId) {
			return Content.builder()
						  .type("input_file")
						  .fileId(fileId)
						  .build();
		}

		public static Content inputText(String text) {
			return Content.builder()
						  .type("input_text")
						  .text(text)
						  .build();
		}
	}
}