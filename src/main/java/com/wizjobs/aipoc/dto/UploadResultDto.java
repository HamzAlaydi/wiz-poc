package com.wizjobs.aipoc.dto;

import lombok.Builder;
import lombok.Value;

import java.util.List;

@Value
@Builder(toBuilder = true)
public class UploadResultDto {
	Integer candidateId;
	List<FileDto> files;
}