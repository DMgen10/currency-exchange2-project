package org.dm.dao;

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
}
