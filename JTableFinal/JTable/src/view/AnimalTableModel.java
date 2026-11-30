package view;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import model.Animal;

public class AnimalTableModel extends AbstractTableModel {

    private static final long serialVersionUID = 1L;

    private static final String[] COLUNAS =
            { "Brinco", "Nome", "Raca", "Sexo", "Peso (kg)", "Nascimento", "Lote", "Vacinado" };

    private static final int COL_PESO = 4;
    private static final int COL_VACINADO = 7;

    private List<Animal> lista = new ArrayList<>();

    public void setLista(List<Animal> novaLista) {
        this.lista = novaLista;
        fireTableDataChanged();
    }

    public Animal getAnimal(int linha) {
        return lista.get(linha);
    }

    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return COLUNAS.length;
    }

    @Override
    public Object getValueAt(int linha, int coluna) {
        Animal a = lista.get(linha);
        switch (coluna) {
            case 0:             return a.getBrinco();
            case 1:             return a.getNome();
            case 2:             return a.getRaca();
            case 3:             return a.getSexo();
            case COL_PESO:      return a.getPeso();
            case 5:             return a.getNascimento();
            case 6:             return a.getLote();
            case COL_VACINADO:  return a.isVacinado();
            default:            return null;
        }
    }

    @Override
    public String getColumnName(int coluna) {
        return COLUNAS[coluna];
    }

    @Override
    public Class<?> getColumnClass(int coluna) {
        if (coluna == COL_VACINADO) return Boolean.class;
        if (coluna == COL_PESO) return Double.class;
        return String.class;
    }
}
