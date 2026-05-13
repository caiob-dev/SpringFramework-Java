package br.com.aluraspring.ScreenMatch.Principal;

import br.com.aluraspring.ScreenMatch.Model.DadosEpisodio;
import br.com.aluraspring.ScreenMatch.Model.DadosSerie;
import br.com.aluraspring.ScreenMatch.Model.DadosTemporada;
import br.com.aluraspring.ScreenMatch.service.ConsumindoApi;
import br.com.aluraspring.ScreenMatch.service.ConverteDados;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {
    private final String Endereco = "https://omdbapi.com/?t=";

    private final String API_KEY = "&apikey=1d121f24";

    private ConsumindoApi consumo = new ConsumindoApi();

    private ConverteDados converteDados = new ConverteDados();

    private Scanner leitura = new Scanner(System.in);

    public void exibeDados() {
        System.out.println("Digite o nome da serie: ");
        var nomeSerie = leitura.nextLine();
        var json = consumo.obterDados(Endereco +  nomeSerie.replace(" ", "") + API_KEY);
        DadosSerie dadosSerie = converteDados.obterDados(json, DadosSerie.class);
        System.out.println(dadosSerie);

        List<DadosTemporada> temporadas = new ArrayList<>();

		for (int i = 1; i <= dadosSerie.totalTemporadas(); i++) {
			json = consumo.obterDados(Endereco +  nomeSerie.replace(" ", "") + "&season=" + i + API_KEY);
			DadosTemporada dadosTemporada = converteDados.obterDados(json, DadosTemporada.class);
			temporadas.add(dadosTemporada);
		}

		temporadas.forEach(System.out::println);

        //Todos os nomes de episódio de cada temporada                mesma coisa que fazer e -> sout(e)
        temporadas.forEach(t -> t.episodios().forEach(System.out::println));
    }
}
