package equilibra.support;

import equilibra.model.Cartao;
import equilibra.model.Carteira;
import equilibra.model.DespesaFatura;
import equilibra.model.Usuario;
import equilibra.repository.CartaoRepository;
import equilibra.repository.CarteiraRepository;
import equilibra.repository.DespesaRepository;
import equilibra.repository.UsuarioRepository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Implementações dos repositórios que guardam tudo em memória, usadas apenas nos
 * testes. Elas provam que as regras de negócio não dependem do MySQL.
 */
public final class RepositoriosEmMemoria {

    private RepositoriosEmMemoria() {
    }

    public static class Usuarios implements UsuarioRepository {
        private final List<Usuario> usuarios = new ArrayList<>();
        private int proximoId = 1;

        @Override
        public void inserir(Usuario usuario) {
            usuario.setId(proximoId++);
            Usuario gravado = new Usuario(usuario.getNome(), usuario.getEmail(), usuario.getSenha());
            gravado.setId(usuario.getId());
            usuarios.add(gravado);
        }

        @Override
        public boolean existePorEmail(String email) {
            return usuarios.stream().anyMatch(u -> u.getEmail().equalsIgnoreCase(email));
        }

        @Override
        public Usuario buscarPorLogin(String login) {
            for (Usuario u : usuarios) {
                if (u.getEmail().equalsIgnoreCase(login) || u.getNome().equalsIgnoreCase(login)) {
                    Usuario copia = new Usuario(u.getNome(), u.getEmail(), u.getSenha());
                    copia.setId(u.getId());
                    return copia;
                }
            }
            return null;
        }
    }

    public static class Carteiras implements CarteiraRepository {
        private final Map<Integer, Carteira> carteiras = new HashMap<>();
        private int proximoId = 1;

        @Override
        public void inserir(Carteira carteira) {
            carteira.setId(proximoId++);
            carteiras.put(carteira.getId(), carteira);
        }

        @Override
        public List<Carteira> buscarPorUsuario(int usuarioId) {
            List<Carteira> resultado = new ArrayList<>();
            for (Carteira c : carteiras.values()) {
                if (c.getUsuario().getId() == usuarioId) {
                    resultado.add(c);
                }
            }
            return resultado;
        }

        @Override
        public Carteira buscarPorId(int id) {
            return carteiras.get(id);
        }

        @Override
        public void atualizar(Carteira carteira) {
            carteiras.put(carteira.getId(), carteira);
        }

        @Override
        public void remover(int id) {
            carteiras.remove(id);
        }

        public int total() {
            return carteiras.size();
        }
    }

    public static class Cartoes implements CartaoRepository {
        private final Map<Integer, Cartao> cartoes = new HashMap<>();
        private int proximoId = 1;

        @Override
        public void inserir(Cartao cartao) {
            cartao.setId(proximoId++);
            cartoes.put(cartao.getId(), cartao);
        }

        @Override
        public List<Cartao> buscarPorCarteiraId(int carteiraId) {
            List<Cartao> resultado = new ArrayList<>();
            for (Cartao c : cartoes.values()) {
                if (c.getCarteira().getId() == carteiraId) {
                    resultado.add(c);
                }
            }
            return resultado;
        }

        @Override
        public Cartao buscarPorId(int id) {
            return cartoes.get(id);
        }

        @Override
        public void atualizar(Cartao cartao) {
            cartoes.put(cartao.getId(), cartao);
        }

        @Override
        public void remover(int id) {
            cartoes.remove(id);
        }

        public int total() {
            return cartoes.size();
        }
    }

    public static class Despesas implements DespesaRepository {
        private final Map<Integer, DespesaFatura> despesas = new HashMap<>();
        private final Map<Integer, Integer> cartaoDaDespesa = new HashMap<>();
        private int proximoId = 1;

        @Override
        public void inserir(int cartaoId, DespesaFatura despesa) {
            despesa.setId(proximoId++);
            despesa.setCartaoId(cartaoId);
            despesas.put(despesa.getId(), despesa);
            cartaoDaDespesa.put(despesa.getId(), cartaoId);
        }

        @Override
        public List<DespesaFatura> buscarPorCartaoId(int cartaoId) {
            List<DespesaFatura> resultado = new ArrayList<>();
            for (Map.Entry<Integer, Integer> entrada : cartaoDaDespesa.entrySet()) {
                if (entrada.getValue() == cartaoId) {
                    resultado.add(despesas.get(entrada.getKey()));
                }
            }
            return resultado;
        }

        @Override
        public DespesaFatura buscarPorId(int id) {
            return despesas.get(id);
        }

        @Override
        public void atualizar(DespesaFatura despesa) {
            despesas.put(despesa.getId(), despesa);
        }

        @Override
        public void remover(int id) {
            despesas.remove(id);
            cartaoDaDespesa.remove(id);
        }

        @Override
        public void removerPorCartao(int cartaoId) {
            for (DespesaFatura d : buscarPorCartaoId(cartaoId)) {
                remover(d.getId());
            }
        }

        public int total() {
            return despesas.size();
        }
    }
}
