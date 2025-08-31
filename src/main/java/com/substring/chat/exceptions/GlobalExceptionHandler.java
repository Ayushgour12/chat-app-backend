package com.substring.chat.exceptions;  // New package for exceptions

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageExceptionHandler;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice  // <- Sabhi controllers ke errors ko handle karega
public class GlobalExceptionHandler {

    // 1. Handle REST API Exceptions (e.g., Room not found)
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntimeException(RuntimeException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)  // HTTP 400
                .body(ex.getMessage());  // Error message frontend ko dikhega
    }

    @ExceptionHandler(RoomNotFoundException.class)
    public ResponseEntity<String> handleRoomNotFound(RoomNotFoundException ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND) // HTTP 404
                .body(ex.getMessage());
    }

    // 2. Handle WebSocket Exceptions (e.g., Message failed)
    @MessageExceptionHandler(RuntimeException.class)
    public String handleWebSocketException(RuntimeException ex) {
        return ex.getMessage();  // STOMP client ko error message jayega
    }
}