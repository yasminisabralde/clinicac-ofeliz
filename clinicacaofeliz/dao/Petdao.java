package dao;

import model.Pet;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PetDAO {

    public PetDAO() {
        criarTabela();
    }

    // Cria a tabela automaticamente na primeira execução
    private void criarTabela() {
        String sql = "CREATE TABLE IF NOT EXISTS pet ("
                   + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                   + "nome TEXT NOT NULL, "
                   + "raca TEXT, "
                   + "idade INTEGER)";

        try (Connection conn = ConnectionFactory.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela: " + e.getMessage());
        }
    }

    public void salvar(Pet pet) {
        String sql = "INSERT INTO pet (nome, raca, idade) VALUES (?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pet.getNome());
            ps.setString(2, pet.getRaca());
            ps.setInt(3, pet.getIdade());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao salvar pet: " + e.getMessage());
        }
    }

    public List<Pet> listar() {
        List<Pet> pets = new ArrayList<>();
        String sql = "SELECT * FROM pet";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Pet pet = new Pet();
                pet.setId(rs.getInt("id"));
                pet.setNome(rs.getString("nome"));
                pet.setRaca(rs.getString("raca"));
                pet.setIdade(rs.getInt("idade"));
                pets.add(pet);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar pets: " + e.getMessage());
        }

        return pets;
    }
}