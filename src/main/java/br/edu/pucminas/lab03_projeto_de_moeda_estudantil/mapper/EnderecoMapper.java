package br.edu.pucminas.lab03_projeto_de_moeda_estudantil.mapper;

import br.edu.pucminas.lab03_projeto_de_moeda_estudantil.dto.EnderecoDTO;
import br.edu.pucminas.lab03_projeto_de_moeda_estudantil.model.Endereco;

/**
 * Conversao entre a entidade {@link Endereco} e o {@link EnderecoDTO}.
 * Centraliza o mapeamento que antes estava duplicado em AlunoService e
 * EmpresaParceiraService.
 */
public final class EnderecoMapper {

    private EnderecoMapper() {
    }

    public static Endereco toEntity(EnderecoDTO dto) {
        if (dto == null) {
            return null;
        }
        Endereco endereco = new Endereco();
        endereco.setLogradouro(dto.logradouro());
        endereco.setNumero(dto.numero());
        endereco.setComplemento(dto.complemento());
        endereco.setBairro(dto.bairro());
        endereco.setCidade(dto.cidade());
        endereco.setEstado(dto.estado());
        endereco.setCep(dto.cep());
        return endereco;
    }

    public static EnderecoDTO toDTO(Endereco endereco) {
        if (endereco == null) {
            return null;
        }
        return new EnderecoDTO(
                endereco.getLogradouro(),
                endereco.getNumero(),
                endereco.getComplemento(),
                endereco.getBairro(),
                endereco.getCidade(),
                endereco.getEstado(),
                endereco.getCep());
    }
}
