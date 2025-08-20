package com.wizjobs.aipoc.mapper;

import com.wizjobs.aipoc.dto.AIModelConfigResponseDto;
import com.wizjobs.aipoc.dto.AiModelConfigRequestDto;
import com.wizjobs.aipoc.entity.AiModelConfig;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING, uses = {
		UseCaseMapper.class, AiModelMapper.class })
public interface AIConfigMapper {

	AiModelConfig toEntity(AiModelConfigRequestDto aiModelConfigRequestDto);

	AIModelConfigResponseDto toDto(AiModelConfig aiModelConfig);

	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	void partialUpdate(
			AiModelConfigRequestDto aiModelConfigResponseDto, @MappingTarget AiModelConfig aiModelConfig);
}