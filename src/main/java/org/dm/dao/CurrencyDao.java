package org.dm.dao;

import org.dm.model.Currency;
import org.dm.util.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CurrencyDao {

    public List<Currency> findAll(){
        String sql = "SELECT * FROM currencies ORDER BY id;";
        List<Currency> currencies = new ArrayList<>();
        try(Connection connection = ConnectionManager.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery()){
            while (resultSet.next()){
                currencies.add(new Currency(
                        resultSet.getInt("id"),
                        resultSet.getString("full_name"),
                        resultSet.getString("code"),
                        resultSet.getString("sign")
                ));
            }
        } catch (SQLException exception){
            throw new RuntimeException(exception);
        }
        return currencies;
    }

    public Optional<Currency> findByCode(String code) {
        String sql = "SELECT id, code, full_name, sign FROM currencies WHERE code = ?";

        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, code);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(buildCurrency(resultSet));
                }
            }
        } catch (SQLException exception) {
            throw new RuntimeException(exception);
        }

        return Optional.empty();
    }

    private Currency buildCurrency(ResultSet resultSet) throws SQLException {
        return new Currency(
                resultSet.getInt("id"),
                resultSet.getString("full_name"),
                resultSet.getString("code"),
                resultSet.getString("sign")
        );
    }
}
