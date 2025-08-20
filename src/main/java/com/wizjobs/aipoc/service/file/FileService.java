package com.wizjobs.aipoc.service.file;

import com.wizjobs.aipoc.dto.UploadResultDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FileService {

	UploadResultDto uploadAndSave(Integer candidateId, List<MultipartFile> files);
}