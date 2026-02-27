package com.shulepov.truckdrivers.exception;

/**
 * <summary>
 * Исключение, выбрасываемое при отсутствии запрашиваемого ресурса.
 */
public class ResourceNotFoundException extends RuntimeException {
    
    /**
     * <summary>
     * Создает новое исключение с указанным сообщением.
     * </summary>
     * <param name="message">Сообщение об ошибке</param>
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
}