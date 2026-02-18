package br.com.jordansantos.swplanet_api.domain;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlanetService {
  private final PlanetRepository planetRepository;

  public PlanetService(PlanetRepository repository) {
    this.planetRepository = repository;
  }

  public Planet create(Planet planet) {
    return planetRepository.save(planet);
  }
}
