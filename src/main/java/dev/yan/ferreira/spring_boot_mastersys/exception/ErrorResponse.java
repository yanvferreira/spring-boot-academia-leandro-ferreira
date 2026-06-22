package dev.yan.ferreira.spring_boot_mastersys.exception;

import java.time.LocalDateTime;
import java.util.List;

public record ErrorResponse(
    LocalDateTime timestamp,
    Integer status,
    String erro,
    List<String> mensagens
) {

}
