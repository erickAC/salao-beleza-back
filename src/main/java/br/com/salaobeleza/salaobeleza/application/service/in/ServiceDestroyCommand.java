package br.com.salaobeleza.salaobeleza.application.service.in;

import java.util.UUID;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class ServiceDestroyCommand {
  private final UUID id;
}
