package com.wizjobs.aipoc.controller;

import com.wizjobs.aipoc.dto.GroupRequestDto;
import com.wizjobs.aipoc.dto.GroupResponseDto;
import com.wizjobs.aipoc.dto.GroupUseCaseDto;
import com.wizjobs.aipoc.dto.ResponseDto;
import com.wizjobs.aipoc.service.group.GroupService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDateTime;
import java.util.List;

import static com.wizjobs.aipoc.util.ResponseStatus.SUCCESS;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/group")
class GroupController {

	private final GroupService groupService;

	@PostMapping
	public ResponseEntity<ResponseDto<GroupResponseDto>> createGroup(@Valid @RequestBody GroupRequestDto requestDto) {
		GroupResponseDto groupResponseDto = groupService.create(requestDto);
		ResponseDto<GroupResponseDto> response =
				ResponseDto.<GroupResponseDto>builder()
						   .status(SUCCESS)
						   .statusCode(HttpStatus.CREATED.value())
						   .message("Group created successfully")
						   .timestamp(LocalDateTime.now())
						   .data(groupResponseDto)
						   .build();
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	@GetMapping
	public Page<GroupResponseDto> getAllGroups(
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size,
			@RequestParam(defaultValue = "id") String sortBy,
			@RequestParam(defaultValue = "true") boolean ascending
	) {
		Sort sort = ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
		Pageable pageable = PageRequest.of(page, size, sort);
		return groupService.findAll(pageable);
	}

	@PutMapping("/{id}")
	public ResponseEntity<ResponseDto<GroupResponseDto>> updateGroup(
			@PathVariable Long id,
			@RequestBody @Valid GroupRequestDto groupDto) {
		GroupResponseDto groupResponseDto = groupService.updateGroup(id, groupDto);
		ResponseDto<GroupResponseDto> response =
				ResponseDto.<GroupResponseDto>builder()
						   .status(SUCCESS)
						   .statusCode(HttpStatus.OK.value())
						   .message("Group updated successfully")
						   .timestamp(LocalDateTime.now())
						   .data(groupResponseDto)
						   .build();
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	@GetMapping("/usecases")
	public ResponseEntity<ResponseDto<List<GroupUseCaseDto>>> getAllGroupsWithUseCases() {
		List<GroupUseCaseDto> groupResponseDto = groupService.getAllGroupsWithUseCases();
		ResponseDto<List<GroupUseCaseDto>> response =
				ResponseDto.<List<GroupUseCaseDto>>builder()
						   .status(SUCCESS)
						   .statusCode(HttpStatus.OK.value())
						   .message("Group fetched successfully")
						   .timestamp(LocalDateTime.now())
						   .data(groupResponseDto)
						   .build();
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
}