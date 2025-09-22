public class Cliente {
    public String nome;
    public int id;
    public String telefone;
    public String email;

    public Cliente(String nome, int id, String telefone, String email) {
        this.nome = nome;
        this.id = id;
        this.telefone = telefone;
        this.email = email;
    }

    public String toString() {
        return String.format("<Cliente: id=%d, nome=%s, telefone=%s, email=%s>",
                id, nome, telefone, email);
    }
}
