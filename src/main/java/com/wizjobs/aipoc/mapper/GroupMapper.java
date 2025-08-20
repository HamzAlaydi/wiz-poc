package com.wizjobs.aipoc.mapper;

import com.wizjobs.aipoc.dto.GroupRequestDto;
import com.wizjobs.aipoc.dto.GroupResponseDto;
import com.wizjobs.aipoc.dto.GroupUseCaseDto;
import com.wizjobs.aipoc.entity.Group;
import org.mapstruct.AfterMapping;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING, uses = {
		UseCaseMapper.class })
public interface GroupMapper {

	Group toEntity(GroupRequestDto useCaseGroupDto);

	GroupResponseDto toDto(Group group);
	GroupUseCaseDto toGroupUseCaseDto(Group group);

	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	void partialUpdate(
			GroupRequestDto useCaseGroupDto, @MappingTarget Group group);

	Group toEntity(GroupUseCaseDto groupUseCaseDto);

	@AfterMapping
	default void linkUseCases(@MappingTarget Group group) {
		group.getUseCases().forEach(useCase -> useCase.setGroup(group));
	}

	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	Group partialUpdate(
			GroupUseCaseDto groupUseCaseDto, @MappingTarget Group group);
}