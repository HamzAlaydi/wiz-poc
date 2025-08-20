package com.wizjobs.aipoc.mapper;

import com.wizjobs.aipoc.dto.AIModelResponseDto;
import com.wizjobs.aipoc.dto.AiModelRequestDto;
import com.wizjobs.aipoc.entity.AiModel;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface AiModelMapper {

	AiModel toEntity(AiModelRequestDto aiModelRequestDto);

	AIModelResponseDto toDto(AiModel aiModel);

	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	void partialUpdate(
			AiModelRequestDto aiModelRequestDto, @MappingTarget AiModel aiModel);

	AiModel toEntity(AIModelResponseDto aiModelResponseDto);

	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	AiModel partialUpdate(
			AIModelResponseDto aiModelResponseDto, @MappingTarget AiModel aiModel);
}