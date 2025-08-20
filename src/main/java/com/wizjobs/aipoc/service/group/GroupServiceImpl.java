package com.wizjobs.aipoc.service.group;

import com.wizjobs.aipoc.dto.GroupResponseDto;
import com.wizjobs.aipoc.dto.GroupRequestDto;
import com.wizjobs.aipoc.dto.GroupUseCaseDto;
import com.wizjobs.aipoc.entity.Group;
import com.wizjobs.aipoc.exception.EntityExistsException;
import com.wizjobs.aipoc.exception.NotFoundException;
import com.wizjobs.aipoc.mapper.GroupMapper;
import com.wizjobs.aipoc.repository.GroupRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.stream.Collectors.toList;

@Service
@RequiredArgsConstructor
public class GroupServiceImpl implements GroupService {

	private final GroupRepository repository;
	private final GroupMapper mapper;

	@Override
	@Transactional
	public GroupResponseDto create(GroupRequestDto dto) {
		final String normalizedName = dto.getName().trim().replaceAll("\\s+", " ");
		Group useCase = mapper.toEntity(dto);
		useCase.setName(normalizedName);
		return mapper.toDto(repository.save(useCase));
	}

	@Override
	public Page<GroupResponseDto> findAll(Pageable pageable) {
		return repository.findAll(pageable)
						 .map(mapper::toDto);
	}

	@Transactional
	public GroupResponseDto updateGroup(Long id, GroupRequestDto dto) {
		Group entity = repository.findById(id)
								 .orElseThrow(() -> new NotFoundException("Group not found with id " + id));
		mapper.partialUpdate(dto, entity);
		return mapper.toDto(repository.save(entity));
	}

	@Transactional
	public List<GroupUseCaseDto> getAllGroupsWithUseCases() {
		List<Group> groups = repository.findAllWithUseCases();
		System.out.println(groups);
		return groups.stream()
					 .map(mapper::toGroupUseCaseDto)
					 .toList();
	}
}