package br.com.aluraspring.ScreenMatch;

import br.com.aluraspring.ScreenMatch.Model.DadosSerie;
import br.com.aluraspring.ScreenMatch.service.ConsumindoApi;
import br.com.aluraspring.ScreenMatch.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreenMatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenMatchApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		var consumoApi = new ConsumindoApi();
		var json = consumoApi.obterDados("https://omdbapi.com/?t=Suits&apikey=1d121f24");
		System.out.println(json);
		ConverteDados converteDados = new ConverteDados();
		DadosSerie dadosSerie = converteDados.obterDados(json, DadosSerie.class);
		System.out.println(dadosSerie);
	}
}
