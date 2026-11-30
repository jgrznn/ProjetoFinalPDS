package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import model.Animal;
import model.AnimalRepositorio;
import view.CadastroView;

public class CadastroController implements ActionListener {

    private CadastroView view;
    private AnimalRepositorio repositorio;
    private Animal emEdicao;

    public CadastroController(CadastroView view, AnimalRepositorio repositorio) {
        this.view = view;
        this.repositorio = repositorio;

        this.view.getBtnGravar().addActionListener(this);
        this.view.getBtnEditar().addActionListener(this);
        this.view.getBtnApagar().addActionListener(this);
        this.view.getBtnLimpar().addActionListener(this);
        this.view.getBtnFechar().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == view.getBtnGravar()) {
            gravar();
        } else if (e.getSource() == view.getBtnEditar()) {
            editar();
        } else if (e.getSource() == view.getBtnApagar()) {
            apagar();
        } else if (e.getSource() == view.getBtnLimpar()) {
            limpar();
        } else if (e.getSource() == view.getBtnFechar()) {
            fechar();
        }
    }

    private void gravar() {
        double peso;
        try {
            peso = Double.parseDouble(view.getPeso().trim().replace(',', '.'));
        } catch (NumberFormatException erro) {
            view.mostrarErro("Peso invalido.");
            return;
        }

        Animal animal = new Animal(view.getBrinco().trim(), view.getNome().trim(), view.getRaca(),
                view.getSexo(), peso, view.getNascimento().trim(), view.getLote(), view.isVacinado());

        boolean edicao = emEdicao != null;

        try {
            if (edicao) {
                if (!view.confirmar("Gravar as alteracoes do animal " + emEdicao.getBrinco() + "?")) {
                    return;
                }
                repositorio.atualizar(emEdicao, animal);
            } else {
                repositorio.salvar(animal);
            }
        } catch (IllegalArgumentException erro) {
            view.mostrarErro(erro.getMessage());
            return;
        }

        emEdicao = null;
        view.mostrarMensagem(edicao ? "Animal atualizado com sucesso." : "Animal cadastrado com sucesso.");
        view.atualizarTabela(repositorio.listarTodos());
        view.atualizarStatus("Total de animais: " + repositorio.contar());
        view.limparCampos();
    }

    private void editar() {
        Animal selecionado = view.getAnimalSelecionado();
        if (selecionado == null) {
            view.mostrarErro("Selecione uma linha da tabela.");
            return;
        }
        emEdicao = selecionado;
        view.preencherCampos(selecionado);
        view.atualizarStatus("Editando o animal " + selecionado.getBrinco());
        view.mostrarMensagem("Altere os dados e clique em Gravar.");
    }

    private void apagar() {
        Animal selecionado = view.getAnimalSelecionado();
        if (selecionado == null) {
            view.mostrarErro("Selecione uma linha da tabela.");
            return;
        }
        if (!view.confirmar("Apagar o animal " + selecionado.getBrinco() + " - " + selecionado.getNome() + "?")) {
            return;
        }
        repositorio.remover(selecionado);
        if (selecionado == emEdicao) {
            emEdicao = null;
            view.limparCampos();
        }
        view.atualizarTabela(repositorio.listarTodos());
        view.atualizarStatus("Total de animais: " + repositorio.contar());
        view.mostrarMensagem("Animal apagado com sucesso.");
    }

    private void limpar() {
        emEdicao = null;
        view.limparCampos();
        view.atualizarStatus("Total de animais: " + repositorio.contar());
    }

    private void fechar() {
        if (view.confirmar("Deseja fechar o sistema?")) {
            view.fechar();
        }
    }
}
