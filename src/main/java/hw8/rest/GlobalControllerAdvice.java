package hw8.rest;

import hw8.dto.ErrorDto;
import hw8.exception.NotEnoughMoneyException;
import hw8.exception.RecordNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static org.springframework.http.HttpStatus.*;

@Slf4j
@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalControllerAdvice {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(BAD_REQUEST)
    protected ErrorDto handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        return new ErrorDto(ex.getMessage(), BAD_REQUEST.value());
    }

    @ExceptionHandler(RecordNotFoundException.class)
    @ResponseStatus(NOT_FOUND)
    protected ErrorDto handleRecordNotFoundException(RecordNotFoundException ex) {
        return new ErrorDto("Запись не найдена: " + ex.getMessage(), NOT_FOUND.value());
    }

    @ExceptionHandler(NotEnoughMoneyException.class)
    @ResponseStatus(PAYMENT_REQUIRED)
    protected ErrorDto handleNotEnoughMoneyException(NotEnoughMoneyException ex) {
        return new ErrorDto(ex.getMessage(), PAYMENT_REQUIRED.value());
    }
}
