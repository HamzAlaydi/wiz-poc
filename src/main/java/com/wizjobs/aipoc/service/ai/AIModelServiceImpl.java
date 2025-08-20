package com.wizjobs.aipoc.service.ai;

import com.wizjobs.aipoc.dto.AiModelRequestDto;
import com.wizjobs.aipoc.dto.AIModelResponseDto;
import com.wizjobs.aipoc.entity.AiModel;
import com.wizjobs.aipoc.exception.NotFoundException;
import com.wizjobs.aipoc.mapper.AiModelMapper;
import com.wizjobs.aipoc.repository.AiModelRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
class AIModelServiceImpl implements AIModelService {

	private final AiModelRepository repository;
	private final AiModelMapper mapper;

	@Override
	@Transactional
	public AIModelResponseDto createAiModel(AiModelRequestDto dto) {
		final String normalizedName = dto.getModelName().trim().replaceAll("\\s+", " ");
		AiModel aiModel = mapper.toEntity(dto);
		aiModel.setName(normalizedName);
		return mapper.toDto(repository.save(aiModel));
	}

	@Override
	@Transactional
	public Page<AIModelResponseDto> findAllModels(Pageable pageable) {
		return repository.findAll(pageable)
						 .map(mapper::toDto);
	}

	@Transactional
	public AIModelResponseDto updateAiModel(Long id, AiModelRequestDto dto) {
		AiModel entity = repository.findById(id)
								   .orElseThrow(() -> new NotFoundException("AI Model not found with id " + id));
		mapper.partialUpdate(dto, entity);
		return mapper.toDto(repository.save(entity));
	}

}