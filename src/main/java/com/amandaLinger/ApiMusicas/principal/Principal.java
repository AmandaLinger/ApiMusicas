package com.amandaLinger.ApiMusicas.principal;

import com.amandaLinger.ApiMusicas.model.Artista;
import com.amandaLinger.ApiMusicas.model.Musica;
import com.amandaLinger.ApiMusicas.model.TipoArtista;
import com.amandaLinger.ApiMusicas.repository.ArtistaRepository;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Principal {
    private final ArtistaRepository repositorio;

    Scanner leitura = new Scanner(System.in);

    public Principal(ArtistaRepository repositorio) {
        this.repositorio = repositorio;
    }

    public void exibeMenu(){
        var opcao = -1;
        while(opcao != 9){
            var menu = """
                    *** SCREEN SOUND MÚSICAS ***
                    
                    1 - Cadastrar artista
                    2 - Cadastrar música
                    3 - Listar músicas
                    4 - Buscar músicas por artista
                    5 - Pesquisar dados sobre um artista
                    
                    9 - Sair
                    """;
            System.out.println(menu);
            opcao = leitura.nextInt();
            leitura.nextLine();


            switch(opcao){
                case 1:
                    cadastrarArtistas();
                    break;

                case 2:
                    cadastrarMusicas();
                    break;
                case 3:
                    listarMusicas();
                    break;
                case 4:
                    pesquisarDadosDoArtista();
                    break;
                case 5:
                    pesquisarDadosDaMusica();
                    break;

                case 9:
                    System.out.println("Saindo...");
                    break;
            }
        }
    }

    private void pesquisarDadosDaMusica() {
    }

    private void pesquisarDadosDoArtista() {
    }

    private void listarMusicas() {
        List<Artista> artistas = repositorio.findAll();
        artistas.forEach(System.out::println);
    }

    private void cadastrarMusicas() {
        System.out.println( "Cadastrar música de qual artista?");
        var nome = leitura.nextLine();
        Optional<Artista> artista = repositorio.findByNomeContainingIgnoreCase(nome);
        if(artista.isPresent()){
            System.out.println("Informe o título da musica");
            var nomeMusica = leitura.nextLine();
            Musica musica = new Musica(nomeMusica);
            musica.setArtista(artista.get());
            artista.get().getMusicas().add(musica);
            repositorio.save(artista.get());
        } else {
            System.out.println("Artista não encontrado");
        }
    }

    private void cadastrarArtistas() {
        var cadastrarNovo = "S";
        while(cadastrarNovo.equalsIgnoreCase("S")) {
            System.out.println("Informe o nome desse artista");
            var nome = leitura.nextLine();
            System.out.println("Informe o tipo desse artista (solo, dupla ou banda)");
            var tipo = leitura.nextLine();
            TipoArtista tipoArtista = TipoArtista.valueOf(tipo.toUpperCase());

            Artista artista = new Artista(nome, tipoArtista);
            repositorio.save(artista);

            System.out.println("Cadastrar novo artista? (S/N)");
            cadastrarNovo = leitura.nextLine();
        }
    }
}
