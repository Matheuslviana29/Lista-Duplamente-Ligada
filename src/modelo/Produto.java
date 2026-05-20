package modelo;

public class Produto {
    private int id; // <- NOVO ATRIBUTO
    private String categoria;
    private float preco;

    public Produto(int id, String categoria, float preco) {
        this.id = id;
        this.categoria = categoria;
        this.preco = preco;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public float getPreco() {
        return preco;
    }

    public void setPreco(float preco) {
        this.preco = preco;
    }

    @Override
    public String toString() {
        return "Produto{" +
                "id=" + id +
                ", categoria='" + categoria + '\'' +
                ", preco=" + preco +
                '}';
    }
}
