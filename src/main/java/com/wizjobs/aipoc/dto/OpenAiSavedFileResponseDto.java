package com.wizjobs.aipoc.dto;

import lombok.Builder;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.beans.factory.annotation.Autowired;

@Value
@Builder
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class OpenAiSavedFileResponseDto {
	String object;
	String id;
	String purpose;
	String filename;
	Long bytes;
	Long created_at;
	Long expires_at;
	String status;
	String status_details;
}