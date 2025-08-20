package com.wizjobs.aipoc.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Value;

import java.time.LocalDateTime;
import java.util.List;

@NoArgsConstructor
public class PageResponse<T> {

	List<T> item;
	int page;
	int size;
	long totalElements;
	int totalPages;
	String sort;

	public PageResponse(List<T> content, int number, int size, long totalElements, int totalPages, String string) {
	}
}