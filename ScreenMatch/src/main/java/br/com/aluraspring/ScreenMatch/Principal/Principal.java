package br.com.aluraspring.ScreenMatch.Principal;

import br.com.aluraspring.ScreenMatch.Models.DadosEpisodio;
import br.com.aluraspring.ScreenMatch.Models.DadosSerie;
import br.com.aluraspring.ScreenMatch.Models.DadosTemporada;
import br.com.aluraspring.ScreenMatch.Models.Episodios;
import br.com.aluraspring.ScreenMatch.service.ConsumindoApi;
import br.com.aluraspring.ScreenMatch.service.ConverteDados;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Principal {
    private final String Endereco = "https://omdbapi.com/?t=";

    private final String API_KEY = "&apikey=1d121f24";

    private ConsumindoApi consumo = new ConsumindoApi();

    private ConverteDados converteDados = new ConverteDados();

    private Scanner leitura = new Scanner(System.in);

    public void exibeDados() {
        System.out.println("Digite o nome da serie: ");
        var nomeSerie = leitura.nextLine();
        var json = consumo.obterDados(Endereco +  nomeSerie.replace(" ", "+") + API_KEY);
        DadosSerie dadosSerie = converteDados.obterDados(json, DadosSerie.class);
        System.out.println(json);
        System.out.println(dadosSerie);

        List<DadosTemporada> temporadas = new ArrayList<>();

		for (int i = 1; i <= dadosSerie.totalTemporadas(); i++) {
			json = consumo.obterDados(Endereco +  nomeSerie.replace(" ", "+") + "&season=" + i + API_KEY);
			DadosTemporada dadosTemporada = converteDados.obterDados(json, DadosTemporada.class);
			temporadas.add(dadosTemporada);
		}

		temporadas.forEach(System.out::println);

        //Todos os nomes de episódio de cada temporada                mesma coisa que fazer e -> sout(e)
        //temporadas.forEach(t -> t.episodios().forEach(System.out::println));

        List<DadosEpisodio> dadosEpisodios = temporadas.stream()
                        .flatMap(t-> t.episodios().stream())
                                .collect(Collectors.toList());

        System.out.println("\n Top 5 melhores episódios de: " + nomeSerie);
        dadosEpisodios.stream()
                        .filter(e -> !e.avaliacao().equalsIgnoreCase("N/A"))
                                .sorted(Comparator.comparing(DadosEpisodio::avaliacao).reversed())
                                .limit(5)
                                        .forEach(System.out::println);

        List<Episodios> episodios = temporadas.stream()
                .flatMap(t -> t.episodios().stream()
                        .map(d -> new Episodios(t.numerosTemporadas(), d)) //precisamos do numeros de temporadas que ta em temporadas e o proprio dadosEpisodios
                ).collect(Collectors.toList());

        episodios.forEach(System.out::println);


        System.out.println("Digite a partir de ano você deseja buscar por temporadas");
        var ano = leitura.nextInt();
        leitura.nextLine();

        LocalDate dataBusca = LocalDate.of(ano, 1,1);
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        episodios.stream()
                .filter(e -> e.getDataLancamento() != null & e.getDataLancamento().isAfter(dataBusca))
                .forEach(e -> System.out.println("Temporada: " + e.getTemporadas()
                + " Episódio: " + e.getTitulo() + " Data de lançamento" + dtf.format(e.getDataLancamento())
                ));

    }
}
