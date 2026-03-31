package com.example.ac1;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.ac1.models.Diretor;
import com.example.ac1.models.Filme;
import com.example.ac1.repositories.DiretorRepository;
import com.example.ac1.repositories.FilmeRepository;

@SpringBootApplication
public class Ac1Application {

    public static void main(String[] args) {
        SpringApplication.run(Ac1Application.class, args);
    }

    @Bean
    public CommandLineRunner init(
            @Autowired FilmeRepository filmeRepository,
            @Autowired DiretorRepository diretorRepository) {
        return args -> {

            System.out.println("INSERINDO DIRETORES");
            // Inserindo 2 diretores
            Diretor d1 = new Diretor(null, "Martin Scorsese", null);  
            Diretor d2 = new Diretor(null, "Quentin Tarantino", null);  

            // Salvando os diretores
            d1 = diretorRepository.save(d1);
            d2 = diretorRepository.save(d2);

            System.out.println(" INSERINDO FILMES");
            // Inserindo 4 filmes
            Filme f1 = new Filme(null, "Como treinar seu dragão", 99, d1);  
            Filme f2 = new Filme(null, "As avesturas de Ip", 121, d2);  
            Filme f3 = new Filme(null, "Menino Maluquinho", 77, d1);  
            Filme f4 = new Filme(null, "Gato de Botas", 119 , d2);  

            // Salvando os filmes
            f1 = filmeRepository.save(f1);
            f2 = filmeRepository.save(f2);
            f3 = filmeRepository.save(f3);
            f4 = filmeRepository.save(f4);

            // Consultas e Exibição no console

            System.out.println("\n FILMES COM DURAÇÃO MAIOR QUE 100 ");
            List<Filme> filmesMaiorDuracao = filmeRepository.findByDuracaoGreaterThan(100);
            filmesMaiorDuracao.forEach(System.out::println);

            System.out.println("\n FILMES COM DURAÇÃO MENOR OU IGUAL A 100 ");
            List<Filme> filmesMenorOuIgual = filmeRepository.findByDuracaoLessThanEqual(100);
            filmesMenorOuIgual.forEach(System.out::println);

            System.out.println("\n FILMES COM TÍTULO COMEÇANDO COM 'C' ");
            List<Filme> filmesTitulo = filmeRepository.findByTituloStartingWith("C");
            filmesTitulo.forEach(System.out::println);

            System.out.println("\n DIRETORES COM NOME COMEÇANDO COM 'M' ");
            List<Diretor> diretoresNome = diretorRepository.findByNomeStartingWith("M");
            diretoresNome.forEach(System.out::println);

            System.out.println("\n DIRETOR BUSCADO POR ID COM FILMES");
            Diretor diretorCompleto = diretorRepository.buscarDiretorComFilmes(d1.getId());
            System.out.println("Diretor: " + diretorCompleto.getNome());
            diretorCompleto.getFilmes().forEach(System.out::println);
        };
    }
}