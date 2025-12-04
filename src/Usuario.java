public record Usuario(String nome, int idade, String email) {
    public String toCsv(){
    return nome + ";" + idade + ";" + email;
    }
}
