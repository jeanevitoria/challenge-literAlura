package com.alura.challenge;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.alura.challenge.api.controller.AutorController;
import com.alura.challenge.api.controller.LivroController;
import com.alura.challenge.api.dto.DadosLivro;
import com.alura.challenge.api.entities.Autor;
import com.alura.challenge.api.entities.Livro;

@SpringBootApplication
public class ApiApplication implements CommandLineRunner {

	private final Scanner scanner = new Scanner(System.in);
	private final LivroController livroController;
	private final AutorController autorController;

	public ApiApplication(LivroController livroController, AutorController autorController) {
		this.livroController = livroController;
		this.autorController = autorController;
	}

	public static void main(String[] args) {
		SpringApplication.run(ApiApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		boolean stop = false;

		while (!stop) {
			System.out.println("\n******************************************");
			System.out.println("          MENU DA LITERALURA");
			System.out.println("******************************************");
			System.out.println("1. Buscar livro por título.");
			System.out.println("2. Consultar autores de um livro.");
			System.out.println("3. Buscar autores vivos por ano.");
			System.out.println("4. Buscar livros por idioma");
			System.out.println("5. Consultar livros salvos.");
			System.out.println("6. Sair");
			System.out.print("Escolha uma opção: ");

			int option;
			try {
				option = Integer.parseInt(scanner.nextLine());
			} catch (NumberFormatException e) {
				System.out.println("Opção inválida! Digite um número.");
				continue;
			}

			switch (option) {
				case 1:
					System.out.print("Informe o título do livro: ");
					String titulo = scanner.nextLine();
					List<DadosLivro> livrosPorTitulo = livroController.buscarLivrosPorTitulo(titulo);
					livrosPorTitulo.forEach(System.out::println);
					break;

				case 2:
					System.out.print("Informe o título do livro: ");
					String nome = scanner.nextLine();
					Autor autor = autorController.consultarAtoresDeLivro(nome);
					System.out.println(autor.toString());
					break;

				case 3:
					System.out.print("Informe o ano: ");
					String ano = scanner.nextLine();
					Autor autorVivo = autorController.buscarAutoresVivosPorAno(ano);
					System.out.println(autorVivo.toString());
					break;

				case 4:
					System.out.print("Informe o idioma: ");
					String idioma = scanner.nextLine();
					List<DadosLivro> livrosPorIdioma = livroController.buscarLivrosPorIdioma(idioma);
					livrosPorIdioma.forEach(System.out::println);
					break;

				case 5:
					List<Livro> livros = livroController.getLivrosDB();
					livros.forEach(System.out::println);
					break;

				case 6:
					stop = true;
					System.out.println("Saindo...");
					break;

				default:
					System.out.println("Opção inválida!");
					break;
			}
		}

		scanner.close();
	}
}