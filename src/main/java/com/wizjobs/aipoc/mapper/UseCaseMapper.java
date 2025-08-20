package com.wizjobs.aipoc.mapper;

import com.wizjobs.aipoc.dto.UseCaseRequestDto;
import com.wizjobs.aipoc.dto.UseCaseResponseDto;
import com.wizjobs.aipoc.entity.UseCase;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface UseCaseMapper {

	UseCase toEntity(UseCaseRequestDto useCaseRequestDto);

	UseCaseResponseDto toDto(UseCase useCase);

	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	void partialUpdate(
			UseCaseRequestDto useCaseResponseDto, @MappingTarget UseCase useCase);

	UseCase toEntity(UseCaseResponseDto useCaseResponseDto);

	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	UseCase partialUpdate(
			UseCaseResponseDto useCaseResponseDto, @MappingTarget UseCase useCase);
}