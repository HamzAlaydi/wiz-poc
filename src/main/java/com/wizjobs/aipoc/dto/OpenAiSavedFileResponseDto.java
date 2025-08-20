package com.wizjobs.aipoc.dto;

import lombok.Builder;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.beans.factory.annotation.Autowired;

@Value
@Builder
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class OpenAiSavedFileResponseDto {
	String id;
	String object;
	String filename;
	String purpose;
}