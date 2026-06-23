package com.amandaLinger.ApiMusicas.principal;

import java.util.Scanner;

public class Principal {
    public void exibeMenu(){
        Scanner leitura = new Scanner(System.in);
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
    }

    private void cadastrarMusicas() {
    }

    private void cadastrarArtistas() {
    }
}
