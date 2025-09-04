package org.example;

import org.example.DAO.ContatoDAO;
import org.example.model.Contato;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static Scanner leia = new Scanner(System.in);

    public static void main(String[] args) {
        inicio();
    }

    public static void inicio() {
        boolean sair = false;

        System.out.println("""
                MENU
                --------------------------------------------------------------
                1. Cadastrar contato: Nome, Telefone, Email, Observação.
                2. Listar todos os contatos cadastrados.
                3. Buscar contato por nome.
                4. Atualizar dados de um contato (telefone, email, observação).
                5. Remover contato.
                6. Sair do sistema.
                --------------------------------------------------------------
                >""");

        int opcao = leia.nextInt();
        leia.nextLine();

        switch (opcao) {
            case 1: {
                cadastrarContato();
                break;
            }
            case 2:{
                listarContatos();
                break;
            }
            case 3:{
                buscarContatoPorNome();
                break;
            }
            case 4:{
                atualizarContato();
                break;
            }
            case 6: {
                sair = true;
                break;
            }
        }
        if(!sair) {
            inicio();
        }
    }

    public static void cadastrarContato(){
        System.out.println("---Cadastro de Contato---\n");
        inserirDados(1,0);
    }

    public static void listarContatos(){
        System.out.println("------Listar Contatos-----");

        var dao = new ContatoDAO();

        try{
            List<Contato> contatos = dao.listarContatos();
            exibirContatos(contatos);
        }catch(SQLException erro) {
            System.out.println("Erro de conexão com o BD.");
            erro.printStackTrace();
        }
    }

    public static void buscarContatoPorNome() {
        System.out.println("------Buscar Contato Por Nome------");
        System.out.println("Digite o nome do contato que você deseja pesquisar:");
        String nome = leia.nextLine();

        var dao = new ContatoDAO();

        try{
            List<Contato> contatos = dao.buscarContatoPorNome(nome);
            exibirContatos(contatos);
        }catch(SQLException erro){
            System.out.println("Erro ao conectar com o BD.");
            erro.printStackTrace();
        }
    }

    public static void atualizarContato(){
        System.out.println("-- ATUALIZAR CONTATO --");
        List<Integer> idContatos = new ArrayList<>();
        List<Contato> contatos = new ArrayList<>();
        var dao = new ContatoDAO();
        try{
            contatos = dao.listarContatos();
            idContatos = exibirContatos(contatos);
        } catch (SQLException e){
            e.printStackTrace();
        }
        System.out.println("ID do contato para edição:");
        int id = leia.nextInt();
        leia.nextLine();

        if(idContatos.contains(id)){
            inserirDados(2, id);
        } else {
            System.out.println("Opção inválida!");
            atualizarContato();
        }
    }

    public static List<Integer> exibirContatos(List<Contato> contatos){

        List<Integer>  idContatos = new ArrayList<>();

        for (Contato contato : contatos){
            System.out.println("-------------");
            System.out.println("ID: " + contato.getid());
            System.out.println("Nome: " + contato.getNome());
            System.out.println("Telefone: " + contato.getTelefone());
            System.out.println("Email: " + contato.getEmail());
            System.out.println("Observação: " + contato.getObservacao());
            System.out.println("-------------");

            idContatos.add(contato.getid());
        }

        return idContatos;
    }

    public static void inserirDados(int opcao, int id){
        var dao = new ContatoDAO();
        System.out.println("Nome do contato:");
        String nome = leia.nextLine();

        System.out.println("Telefone do contato:");
        String telefone = leia.nextLine();

        System.out.println("Email do contato:");
        String email = leia.nextLine();

        System.out.println("Observação:");
        String observacao = leia.nextLine();

        switch (opcao){
            case 1 ->{
                try{
                    var contato = new Contato(nome, telefone, email, observacao);
                    dao.inserirContato(contato);
                    System.out.println("Contato inserido com sucesso!");
                } catch (SQLException e){
                    e.printStackTrace();
                }
            }
            case 2 ->{
                try{
                    var contato = new Contato(id, nome, telefone, email, observacao);
                    dao.atualizarContato(contato);
                } catch (SQLException e){
                    e.printStackTrace();
                }
            }
        }
    }

    }
