package com.wizjobs.aipoc.service.useCase;

import com.wizjobs.aipoc.dto.UseCaseRequestDto;
import com.wizjobs.aipoc.dto.UseCaseResponseDto;
import com.wizjobs.aipoc.entity.Group;
import com.wizjobs.aipoc.entity.UseCase;
import com.wizjobs.aipoc.exception.EntityExistsException;
import com.wizjobs.aipoc.exception.NotFoundException;
import com.wizjobs.aipoc.mapper.UseCaseMapper;
import com.wizjobs.aipoc.repository.GroupRepository;
import com.wizjobs.aipoc.repository.UseCaseRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UseCaseServiceImpl implements UseCaseService {

	private final UseCaseMapper useCaseMapper;
	private final UseCaseRepository useCaseRepository;
	private final GroupRepository groupRepository;

	@Override
	@Transactional
	public UseCaseResponseDto create(UseCaseRequestDto dto) {
		final String normalizedName = dto.getName().trim().replaceAll("\\s+", " ");
		Group group = groupRepository.findById(dto.getGroupId())
									 .orElseThrow(() -> new NotFoundException("Group not found"));
		UseCase useCase = useCaseMapper.toEntity(dto);
		useCase.setGroup(group);
		useCase.setName(normalizedName);
		return useCaseMapper.toDto(useCaseRepository.save(useCase));
	}

	public Page<UseCaseResponseDto> findAll(Pageable pageable) {
		return useCaseRepository.findAll(pageable)
								.map(useCaseMapper::toDto);

	}

	@Transactional
	public UseCaseResponseDto updateUseCase(Long id, UseCaseRequestDto dto) {
		UseCase entity = useCaseRepository.findById(id)
										  .orElseThrow(() -> new NotFoundException("Use case not found with id " + id));
		useCaseMapper.partialUpdate(dto, entity);
		return useCaseMapper.toDto(useCaseRepository.save(entity));
	}
}