package com.wizjobs.aipoc.mapper;

import com.wizjobs.aipoc.dto.FileDto;
import com.wizjobs.aipoc.entity.File;

public final class FileMapper {
	private FileMapper() {}

	public static FileDto toDto(File entity) {
		return FileDto.builder()
					  .id(entity.getId())
					  .candidateId(entity.getCandidate().getId())
					  .originalFilename(entity.getOriginalFilename())
					  .openAiFileId(entity.getOpenAiFileId())
					  .createdAt(entity.getCreatedAt())
					  .build();
	}
}