package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.List;

public class AnimalRepositorio {

    private static final DateTimeFormatter FORMATO =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private List<Animal> animais = new ArrayList<>();

    public void salvar(Animal a) {
        validar(a, null);
        animais.add(a);
    }

    public void atualizar(Animal original, Animal novo) {
        validar(novo, original);
        animais.set(animais.indexOf(original), novo);
    }

    private void validar(Animal a, Animal ignorar) {
        if (a.getBrinco().trim().isEmpty()) {
            throw new IllegalArgumentException("O brinco e obrigatorio.");
        }
        if (a.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome e obrigatorio.");
        }
        for (Animal outro : animais) {
            if (outro != ignorar && outro.getBrinco().equalsIgnoreCase(a.getBrinco().trim())) {
                throw new IllegalArgumentException("Brinco ja cadastrado.");
            }
        }
        if (a.getRaca() == null || a.getRaca().equals("Selecione...")) {
            throw new IllegalArgumentException("Selecione a raca.");
        }
        if (a.getSexo() == null) {
            throw new IllegalArgumentException("Selecione o sexo.");
        }
        if (a.getPeso() <= 0) {
            throw new IllegalArgumentException("Informe um peso valido.");
        }
        try {
            LocalDate data = LocalDate.parse(a.getNascimento().trim(), FORMATO);
            if (data.isAfter(LocalDate.now())) {
                throw new IllegalArgumentException("O nascimento nao pode ser futuro.");
            }
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Nascimento invalido. Use dd/mm/aaaa.");
        }
        if (a.getLote() == null || a.getLote().equals("Selecione...")) {
            throw new IllegalArgumentException("Selecione o lote.");
        }
    }

    public List<Animal> listarTodos() {
        return new ArrayList<>(animais);
    }

    public void remover(Animal a) {
        animais.remove(a);
    }

    public int contar() {
        return animais.size();
    }
}
