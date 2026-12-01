package br.com.etecfer.enciclopediacopa.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.etecfer.enciclopediacopa.model.Favorito;
import br.com.etecfer.enciclopediacopa.model.Jogador;

public interface FavoritoRepository extends JpaRepository<Favorito, Long> {

    boolean existsByUsuarioIdAndJogadorId(Long usuarioId, Long jogadorId);

    @Query("select f.jogador from Favorito f where f.usuario.id = :usuarioId order by f.id desc")
    List<Jogador> listarJogadores(@Param("usuarioId") Long usuarioId);

    Optional<Favorito> findByUsuarioIdAndJogadorId(Long usuarioId, Long jogadorId);

    // Conta cada usuário uma vez e busca todos os totais na mesma consulta.
    @Query("select f.jogador.id, count(distinct f.usuario.id) from Favorito f "
            + "where f.jogador.id in :jogadorIds group by f.jogador.id")
    List<Object[]> contarPorJogador(@Param("jogadorIds") List<Long> jogadorIds);

    void deleteByJogadorId(Long jogadorId);
}
