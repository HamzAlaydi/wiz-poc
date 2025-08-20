package com.wizjobs.aipoc.service.group;

import com.wizjobs.aipoc.dto.GroupRequestDto;
import com.wizjobs.aipoc.dto.GroupResponseDto;
import com.wizjobs.aipoc.dto.GroupUseCaseDto;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface GroupService {
	GroupResponseDto create(@Valid GroupRequestDto dto);
	Page<GroupResponseDto> findAll(Pageable pageable);
	GroupResponseDto updateGroup(Long id, GroupRequestDto dto);
	List<GroupUseCaseDto> getAllGroupsWithUseCases();
}