package com.wizjobs.aipoc.config;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.wizjobs.aipoc.dto.ErrorDto;
import com.wizjobs.aipoc.exception.NotFoundException;
//import com.wizjobs.aipoc.exception.UnAuthorizedException;
import jakarta.persistence.EntityExistsException;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.ValidationException;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.core.codec.DecodingException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.converter.HttpMessageNotWritableException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.ServletRequestBindingException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.context.request.async.AsyncRequestTimeoutException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.multipart.support.MissingServletRequestPartException;
import org.springframework.web.server.ServerWebInputException;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

import static com.wizjobs.aipoc.util.ResponseStatus.FAILURE;

@EnableWebMvc
@RestControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

	@Override
	protected ResponseEntity<Object> handleMethodArgumentNotValid(
			MethodArgumentNotValidException ex,
			HttpHeaders headers,
			HttpStatusCode status,
			WebRequest request) {
		String errorMessage = ex.getBindingResult()
								.getFieldErrors()
								.stream()
								.map(fieldError -> fieldError.getField() + ": " + fieldError.getDefaultMessage())
								.collect(Collectors.joining(", "));

		ErrorDto message = ErrorDto.builder()
								   .status(FAILURE)
								   .message(errorMessage)
								   .statusCode(HttpStatus.BAD_REQUEST.value())
								   .path(request.getDescription(false))
								   .timestamp(LocalDateTime.now())
								   .build();
		logger.error(message.toString() + " Method: handleMethodArgumentNotValid");
		return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
	}

	@Override
	protected ResponseEntity<Object> handleHttpRequestMethodNotSupported(
			HttpRequestMethodNotSupportedException ex,
			HttpHeaders headers,
			HttpStatusCode status,
			WebRequest request) {
		String causeMessage = (ex.getCause() != null) ? ex.getCause()
														  .getMessage() : " Unknown cause";
		ErrorDto response = ErrorDto.builder()
									.status(FAILURE)
									.message(ex.getMessage() + " " + causeMessage)
									.statusCode(HttpStatus.NOT_FOUND.value())
									.path(request.getDescription(false))
									.timestamp(LocalDateTime.now())
									.build();
		logger.error(response.toString() + " Method: handleHttpRequestMethodNotSupported");

		return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}

	@Override
	protected ResponseEntity<Object> handleServletRequestBindingException(
			ServletRequestBindingException ex,
			HttpHeaders headers,
			HttpStatusCode status,
			WebRequest request) {
		String causeMessage = (ex.getCause() != null) ? ex.getCause()
														  .getMessage() : " Unknown cause";

		ErrorDto response = ErrorDto.builder()
									.status(FAILURE)
									.message(
											"ServletRequestBindingException: " + ex.getMessage() + " " + causeMessage)
									.statusCode(HttpStatus.BAD_REQUEST.value())
									.path(request.getDescription(false))
									.timestamp(LocalDateTime.now())
									.build();
		logger.error(response.toString() + " Method: handleServletRequestBindingException");

		return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}

	@Override
	protected ResponseEntity<Object> handleMissingServletRequestParameter(
			MissingServletRequestParameterException ex,
			HttpHeaders headers,
			HttpStatusCode status,
			WebRequest request) {

		ErrorDto response = ErrorDto.builder()
									.status(FAILURE)
									.message("Missing parameter: " + ex.getParameterName())
									.statusCode(HttpStatus.BAD_REQUEST.value())
									.path(request.getDescription(false))
									.timestamp(LocalDateTime.now())
									.build();
		logger.error(response.toString() + " Method: handleMissingServletRequestParameter");

		return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}

	@Override
	protected ResponseEntity<Object> handleAsyncRequestTimeoutException(
			AsyncRequestTimeoutException ex,
			HttpHeaders headers, HttpStatusCode status,
			WebRequest request) {
		String causeMessage = (ex.getCause() != null) ? ex.getCause()
														  .getMessage() : " Unknown cause";

		ErrorDto response = ErrorDto.builder()
									.status(FAILURE)
									.message(
											"AsyncRequestTimeoutException: " + ex.getMessage() + " " + causeMessage)
									.statusCode(HttpStatus.SERVICE_UNAVAILABLE.value())
									.path(request.getDescription(false))
									.timestamp(LocalDateTime.now())
									.build();
		logger.error(response.toString() + " Method: handleAsyncRequestTimeoutException");

		return new ResponseEntity<>(response, HttpStatus.SERVICE_UNAVAILABLE);
	}

	@Override
	protected ResponseEntity<Object> handleMissingServletRequestPart(
			MissingServletRequestPartException ex,
			HttpHeaders headers, HttpStatusCode status,
			WebRequest request) {

		ErrorDto response = ErrorDto.builder()
									.status(FAILURE)
									.message(
											"Missing servlet request part: " + ex.getRequestPartName())
									.statusCode(HttpStatus.BAD_REQUEST.value())
									.path(request.getDescription(false))
									.timestamp(LocalDateTime.now())
									.build();
		logger.error(response.toString() + " Method: handleMissingServletRequestPart");

		return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}

	@Override
	protected ResponseEntity<Object> handleNoHandlerFoundException(
			NoHandlerFoundException ex,
			HttpHeaders headers,
			HttpStatusCode status, WebRequest request) {

		ErrorDto response = ErrorDto.builder()
									.status(FAILURE)
									.message(
											"No handler found for " + ex.getHttpMethod() + " " + ex.getRequestURL())
									.statusCode(HttpStatus.NOT_FOUND.value())
									.path(request.getDescription(false))
									.timestamp(LocalDateTime.now())
									.build();
		logger.error(response.toString() + " Method: handleNoHandlerFoundException");

		return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
	}

	@Override
	protected ResponseEntity<Object> handleHttpMessageNotReadable(
			HttpMessageNotReadableException ex,
			HttpHeaders headers, HttpStatusCode status,
			WebRequest request) {
		String causeMessage = ex.getCause()
								.getMessage();

		ErrorDto response = ErrorDto.builder()
									.status(FAILURE)
									.message("HttpMessageNotReadableException: " + ex.getMessage() + causeMessage)
									.statusCode(HttpStatus.BAD_REQUEST.value())
									.path(request.getDescription(false))
									.timestamp(LocalDateTime.now())
									.build();
		logger.error(response.toString() + " Method: handleHttpMessageNotReadable");

		return handleExceptionInternal(ex, response, headers, status, request);
	}

	@Override
	protected ResponseEntity<Object> handleHttpMessageNotWritable(HttpMessageNotWritableException ex,
			HttpHeaders headers, HttpStatusCode status,
			WebRequest request) {
		String causeMessage = (ex.getCause() != null) ? ex.getCause()
														  .getMessage() : " Unknown cause";

		ErrorDto response = ErrorDto.builder()
									.status(FAILURE)
									.message("HttpMessageNotWritableException: " + ex.getMessage() + causeMessage)
									.statusCode(HttpStatus.INTERNAL_SERVER_ERROR.value())
									.path(request.getDescription(false))
									.timestamp(LocalDateTime.now())
									.build();
		logger.error(response.toString() + " Method: handleHttpMessageNotWritable");

		return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
	}

	@ExceptionHandler({ NotFoundException.class })
	protected ResponseEntity<ErrorDto> handleNotFoundException(final NotFoundException ex,
			final WebRequest request) {
		String causeMessage = (ex.getCause() != null) ? ex.getCause()
														  .getMessage() : " Unknown cause";
		ErrorDto response = ErrorDto.builder()
									.status(FAILURE)
									.message(ex.getMessage() + causeMessage)
									.statusCode(HttpStatus.NOT_FOUND.value())
									.path(request.getDescription(false))
									.timestamp(LocalDateTime.now())
									.build();
		logger.error(response.toString() + " Method: handleNotFoundException");

		return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
	}

	@Override
	protected ResponseEntity<Object> handleHttpMediaTypeNotSupported(HttpMediaTypeNotSupportedException ex,
			HttpHeaders headers, HttpStatusCode status,
			WebRequest request) {
		String causeMessage = (ex.getCause() != null) ? ex.getCause()
														  .getMessage() : " Unknown cause";
		ErrorDto response = ErrorDto.builder()
									.status(FAILURE)
									.message(ex.getMessage() + ": " + causeMessage)
									.statusCode(HttpStatus.INTERNAL_SERVER_ERROR.value())
									.path(request.getDescription(false))
									.timestamp(LocalDateTime.now())
									.build();
		logger.error(response.toString() + " Method: handleHttpMediaTypeNotSupported");

		return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
	}

	@ExceptionHandler({ IllegalStateException.class,
			DecodingException.class,
			ValidationException.class,
			JsonProcessingException.class,
			ServerWebInputException.class,
			IllegalArgumentException.class,
			ConstraintViolationException.class,
			DataIntegrityViolationException.class,
			MethodArgumentTypeMismatchException.class })
	protected ResponseEntity<Object> handleBadRestRequest(RuntimeException ex,final WebRequest request) {
		ErrorDto response = ErrorDto.builder()
									.status(FAILURE)
									.message(ex.getMessage())
									.statusCode(HttpStatus.BAD_REQUEST.value())
									.path(request.getDescription(false))
									.timestamp(LocalDateTime.now())
									.build();
		logger.error(response.toString() + " Method: handleBadRestRequest");
		return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler({ EntityExistsException.class })
	protected ResponseEntity<Object> handleEntityExists(final EntityExistsException ex, final WebRequest request) {
		ErrorDto response = ErrorDto.builder()
									.status(FAILURE)
									.message(ex.getMessage())
									.statusCode(HttpStatus.CONFLICT.value())
									.path(request.getDescription(false))
									.timestamp(LocalDateTime.now())
									.build();
		logger.error(response.toString() + " Method: handleEntityExists");
		return new ResponseEntity<>(response, HttpStatus.CONFLICT);
	}

	@ExceptionHandler({ RuntimeException.class })
	protected ResponseEntity<Object> handleRuntimeException(final Exception ex, final WebRequest request) {
		String causeMessage = (ex.getCause() != null) ? ex.getCause()
														  .getMessage() : "Unknown cause";
		ErrorDto response = ErrorDto.builder()
									.status(FAILURE)
									.message(ex.getMessage() + ": " + causeMessage)
									.statusCode(HttpStatus.INTERNAL_SERVER_ERROR.value())
									.path(request.getDescription(false))
									.timestamp(LocalDateTime.now())
									.build();
		logger.error(response.toString() + " Method: handleRuntimeException");

		return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
	}
}