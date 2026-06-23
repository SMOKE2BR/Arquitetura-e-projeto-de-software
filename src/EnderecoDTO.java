public class EnderecoDTO {
    private String endereco;
    public EnderecoDTO() {}
    public EnderecoDTO(String endereco) { this.endereco = endereco; }
    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }
    @Override
    public String toString() { return endereco; }
}
