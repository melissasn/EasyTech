package biblioteca;

import java.util.ArrayList;

public class Leitor extends Usuario {

    // Lista de livros favoritos deste leitor
    private ArrayList<Livro> favoritos;

    public Leitor(int id, String nome, String email, String senha) {
        super(id, nome, email, senha);
        this.favoritos = new ArrayList<Livro>();
    }

    public String getPerfil() {
        return "Leitor";
    }

    public boolean podeFavoritar() {
        return true;
    }

    public ArrayList<Livro> getFavoritos() {
        return favoritos;
    }

    public boolean temFavorito(Livro livro) {
        for (int i = 0; i < favoritos.size(); i++) {
            if (favoritos.get(i).getId() == livro.getId()) {
                return true;
            }
        }
        return false;
    }

    public boolean adicionarFavorito(Livro livro) {
        if (temFavorito(livro)) {
            return false;
        }
        favoritos.add(livro);
        return true;
    }

    public boolean removerFavorito(Livro livro) {
        for (int i = 0; i < favoritos.size(); i++) {
            if (favoritos.get(i).getId() == livro.getId()) {
                favoritos.remove(i);
                return true;
            }
        }
        return false;
    }
}
