package com.wizjobs.aipoc.mapper;

import com.wizjobs.aipoc.dto.AiModelConfigRequestDto;
import com.wizjobs.aipoc.dto.CVDto;
import com.wizjobs.aipoc.entity.AiModelConfig;
import com.wizjobs.aipoc.entity.CV;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING, uses = {
		AiModelMapper.class })
public interface CVMapper {

	CV toEntity(CVDto CVDto);

	CVDto toDto(CV CV);

	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	CV partialUpdate(CVDto CVDto, @MappingTarget CV CV);

	AiModelConfig toEntity(AiModelConfigRequestDto aiModelConfigRequestDto);

	AiModelConfigRequestDto toDto(AiModelConfig aiModelConfig);

	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	AiModelConfig partialUpdate(AiModelConfigRequestDto aiModelConfigRequestDto, @MappingTarget AiModelConfig aiModelConfig);
}