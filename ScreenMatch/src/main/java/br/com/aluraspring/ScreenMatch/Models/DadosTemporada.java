package br.com.aluraspring.ScreenMatch.Models;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosTemporada(@JsonAlias("Season") Integer numerosTemporadas,
                             @JsonAlias("Episodes")List<DadosEpisodio> episodios) {
}
