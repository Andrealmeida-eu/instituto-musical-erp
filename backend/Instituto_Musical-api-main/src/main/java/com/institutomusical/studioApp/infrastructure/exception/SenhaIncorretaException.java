package com.institutomusical.studioApp.infrastructure.exception;

public class SenhaIncorretaException extends RuntimeException {
  public SenhaIncorretaException(String message) {
    super(message);
  }
}
