package com.mycompany.cadastroprodutofx;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.scene.input.MouseEvent;

public class ProdutoController {

    @FXML private TextField txtNome;
    @FXML private TextField txtPreco;
    @FXML private TextField txtCategoria;
    @FXML private TextField txtPesq;

    @FXML private TableView<Produto> tabelaProdutos;
    @FXML private TableColumn<Produto, String> colNome;
    @FXML private TableColumn<Produto, Double> colPreco;
    @FXML private TableColumn<Produto, String> colCategoria;

    private ObservableList<Produto> listaProdutos = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colPreco.setCellValueFactory(new PropertyValueFactory<>("preco"));
        colCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));

        carregarProdutos();

        FilteredList<Produto> filtrada = new FilteredList<>(listaProdutos, p -> true);

        txtPesq.textProperty().addListener((obs, oldV, newV) -> {
            filtrada.setPredicate(produto -> {
                if (newV == null || newV.isEmpty()) return true;
                return produto.getNome().toLowerCase().contains(newV.toLowerCase());
            });
        });

        SortedList<Produto> ordenada = new SortedList<>(filtrada);
        ordenada.comparatorProperty().bind(tabelaProdutos.comparatorProperty());

        tabelaProdutos.setItems(ordenada);

        tabelaProdutos.setOnMouseClicked((MouseEvent event) -> {
            if (event.getClickCount() == 2) {
                Produto p = tabelaProdutos.getSelectionModel().getSelectedItem();
                if (p != null) {
                    txtNome.setText(p.getNome());
                    txtPreco.setText(String.valueOf(p.getPreco()));
                    txtCategoria.setText(p.getCategoria());
                }
            }
        });
    }

    @FXML
    private void salvarProduto() {

        limparErros();

        String nome = txtNome.getText().trim();
        String precoTxt = txtPreco.getText().trim();
        String categoria = txtCategoria.getText().trim();

        if (nome.isEmpty() || categoria.isEmpty()) {
            marcarErro(txtNome);
            marcarErro(txtCategoria);
            alerta(Alert.AlertType.WARNING, "Campos obrigatórios", "Preencha todos os campos.");
            return;
        }

        double preco;

        try {
            preco = Double.parseDouble(precoTxt);
            if (preco <= 0) throw new NumberFormatException();
        } catch (Exception e) {
            marcarErro(txtPreco);
            alerta(Alert.AlertType.ERROR, "Preço inválido", "Digite um valor numérico maior que zero.");
            return;
        }

        listaProdutos.add(new Produto(nome, preco, categoria));
        salvarArquivo();
        limparCampos();
        tabelaProdutos.getSelectionModel().clearSelection();
    }

    @FXML
    private void excluirProduto() {

        Produto p = tabelaProdutos.getSelectionModel().getSelectedItem();

        if (p == null) {
            alerta(Alert.AlertType.WARNING, "Atenção", "Selecione um produto.");
            return;
        }

        listaProdutos.remove(p);
        salvarArquivo();
        limparCampos();
    }

    @FXML
    private void editarProduto() {

        Produto p = tabelaProdutos.getSelectionModel().getSelectedItem();

        if (p == null) {
            alerta(Alert.AlertType.WARNING, "Atenção", "Selecione um produto.");
            return;
        }

        try {
            double preco = Double.parseDouble(txtPreco.getText().trim());

            p.setNome(txtNome.getText().trim());
            p.setPreco(preco);
            p.setCategoria(txtCategoria.getText().trim());

            tabelaProdutos.refresh();
            salvarArquivo();
            limparCampos();
            tabelaProdutos.getSelectionModel().clearSelection();

        } catch (Exception e) {
            alerta(Alert.AlertType.ERROR, "Erro", "Preço inválido.");
        }
    }

    private void salvarArquivo() {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("produtos.csv"))) {
            bw.write("Nome,Preco,Categoria");
            bw.newLine();

            for (Produto p : listaProdutos) {
                bw.write(p.getNome() + "," + p.getPreco() + "," + p.getCategoria());
                bw.newLine();
            }

        } catch (IOException e) {
            alerta(Alert.AlertType.ERROR, "Erro de arquivo", "Não foi possível salvar os dados.");
        }
    }

    private void carregarProdutos() {

        listaProdutos.clear();

        try (BufferedReader br = new BufferedReader(new FileReader("produtos.csv"))) {

            String linha = br.readLine();

            while ((linha = br.readLine()) != null) {

                String[] dados = linha.split(",");

                if (dados.length == 3) {
                    listaProdutos.add(new Produto(
                            dados[0],
                            Double.parseDouble(dados[1]),
                            dados[2]
                    ));
                }
            }

        } catch (Exception e) {
        }
    }

    private void limparCampos() {
        txtNome.clear();
        txtPreco.clear();
        txtCategoria.clear();
    }

    private void limparErros() {
        txtNome.getStyleClass().remove("error-field");
        txtPreco.getStyleClass().remove("error-field");
        txtCategoria.getStyleClass().remove("error-field");
    }

    private void marcarErro(TextField campo) {
        if (!campo.getStyleClass().contains("error-field")) {
            campo.getStyleClass().add("error-field");
        }
    }

    private void alerta(Alert.AlertType tipo, String titulo, String msg) {
        Alert a = new Alert(tipo);
        a.setTitle(titulo);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

    @FXML
    private void sairAplicacao() {
        javafx.application.Platform.exit();
    }
}