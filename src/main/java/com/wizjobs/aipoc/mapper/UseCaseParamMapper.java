package com.wizjobs.aipoc.mapper;

import com.wizjobs.aipoc.dto.UseCaseParamDto;
import com.wizjobs.aipoc.dto.UseCaseParamUpdateDto;
import com.wizjobs.aipoc.entity.UseCaseParam;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING, uses = {
		UseCaseMapper.class })
public interface UseCaseParamMapper {

	UseCaseParam toEntity(UseCaseParamDto useCaseParamDto);

	UseCaseParamDto toDto(UseCaseParam useCaseParam);

	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	UseCaseParam partialUpdate(
			UseCaseParamDto useCaseParamDto, @MappingTarget UseCaseParam useCaseParam);

	UseCaseParam toEntity(UseCaseParamUpdateDto useCaseParamUpdateDto);

	UseCaseParamUpdateDto toDto1(UseCaseParam useCaseParam);

	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	UseCaseParam partialUpdate(
			UseCaseParamUpdateDto useCaseParamUpdateDto, @MappingTarget UseCaseParam useCaseParam);
}