package com.montecito.projeto;

import com.montecito.projeto.dao.AcomodacaoDao;
import com.montecito.projeto.dao.ClienteDao;
import com.montecito.projeto.dao.HospedagemDao;
import com.montecito.projeto.dao.ProdutoDao;
import com.montecito.projeto.model.*;
import com.montecito.projeto.service.*;
import com.montecito.projeto.util.FabricaDeObjetos;
import corejava.Console;

import java.io.*;
import java.time.LocalDateTime;
import java.util.Map;

public class Principal {

    private static PrincipalCliente principalCliente =
        FabricaDeObjetos.getInstance(PrincipalCliente.class);

    private static PrincipalAcomodacao principalAcomodacao =
        FabricaDeObjetos.getInstance(PrincipalAcomodacao.class);

    private static PrincipalProduto principalProduto =
        FabricaDeObjetos.getInstance(PrincipalProduto.class);

    private static PrincipalHospedagem principalHospedagem =
            FabricaDeObjetos.getInstance(PrincipalHospedagem.class);

    public static void main(String[] args) {

        recuperarDados();

        boolean continua = true;
        while (continua) {
            System.out.println('\n' + "1. Tratar Clientes");
            System.out.println("2. Tratar Acomodações");
            System.out.println("3. Tratar Hospedagens");
            System.out.println("4. Tratar Produtos");
            System.out.println("5. Sair");

            int opcao = Console.readInt('\n' + "Digite um número entre 1 e 5:");

            switch (opcao) {
                case 1 -> principalCliente.principal();
                case 2 -> principalAcomodacao.principal();
                case 3 -> principalHospedagem.principal();
                case 4 -> principalProduto.principal();
                case 5 -> {
                    salvarDados();
                    continua = false;
                }
                default -> System.out.println('\n' + "Opção inválida!");
            }
        }
    }

    private static void recuperarDados() {
        ClienteDao clienteDao = FabricaDeObjetos.getInstance(ClienteDao.class);
        AcomodacaoDao acomodacaoDao = FabricaDeObjetos.getInstance(AcomodacaoDao.class);
        ProdutoDao produtoDao = FabricaDeObjetos.getInstance(ProdutoDao.class);
        HospedagemDao hospedagemDao = FabricaDeObjetos.getInstance(HospedagemDao.class);

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("dados.dat"))) {
            clienteDao.setMap((Map<Integer, Cliente>) ois.readObject());
            clienteDao.setContador(ois.readInt());

            acomodacaoDao.setMap((Map<Integer, Acomodacao>) ois.readObject());
            acomodacaoDao.setContador(ois.readInt());

            produtoDao.setMap((Map<Integer, Produto>) ois.readObject());
            produtoDao.setContador(ois.readInt());

            hospedagemDao.setMap((Map<Integer, Hospedagem>) ois.readObject());
            hospedagemDao.setContador(ois.readInt());
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo dados.dat não encontrado. Será criado.");
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private static void salvarDados() {
        ClienteDao clienteDao = FabricaDeObjetos.getInstance(ClienteDao.class);
        AcomodacaoDao acomodacaoDao = FabricaDeObjetos.getInstance(AcomodacaoDao.class);
        ProdutoDao produtoDao = FabricaDeObjetos.getInstance(ProdutoDao.class);
        HospedagemDao hospedagemDao = FabricaDeObjetos.getInstance(HospedagemDao.class);

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("dados.dat"))) {
            oos.writeObject(clienteDao.getMap());
            oos.writeInt(clienteDao.getContador());

            oos.writeObject(acomodacaoDao.getMap());
            oos.writeInt(acomodacaoDao.getContador());

            oos.writeObject(produtoDao.getMap());
            oos.writeInt(produtoDao.getContador());

            oos.writeObject(hospedagemDao.getMap());
            oos.writeInt(hospedagemDao.getContador());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
