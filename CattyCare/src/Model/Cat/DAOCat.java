/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Cat;


import Model.Connector;
import java.sql.*;
import java.util.*;
/**
 *
 * @author Lab Informatika
 */

public class DAOCat implements InterfaceDAOCat {
	
	Connection connection;
	final String insert = "INSERT INTO penitipan " + "(nama_pemilik, nama_kucing, nomor_telepon, lama_penitipan, biaya)" + "VALUES (?, ?, ?, ?, ?)";

	final String update = "UPDATE penitipan SET" + "nama_pemilik=?, nama_kucing=?, nomor_telepon=?, lama_penitipan=?, biaya=?" + "WHERE id=?";
	
	final String delete = "DELETE FROM penitipan WHERE id=?";
	
	final String select = "SELECT * FROM penitipan";
	
	public DAOCat() {
		connection = Connector.connection;
	}
	
	@Override
	public void insert(ModelCat cat){
		try {
			PreparedStatement statement = connection.prepareStatement(insert);
			statement.setString(1, cat.getNamaPemilik());
			statement.setString(2, cat.getNamaKucing());
			statement.setInt(3, cat.getNomorTelepon());
			statement.Setint(4, cat.getLamaPenitipan());
			statement.setInt(5, cat.getBiaya());
			
			statement.ExecuteUpdate();
			statement.close();
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	@Override 
	public void update(ModelCat cat) {
		try {
			PreparedStatement statement = connection.prepareStatement(update);
			statement.setString(1, cat.getNamaPemilik());
			statement.setString(2, cat.getNamaKucing());
			statement.setInt(3, cat.getNomorTelepon());
			statement.Setint(4, cat.getLamaPenitipan());
			statement.setInt(5, cat.getBiaya());
			
			statement.ExecuteUpdate();
			statement.close();
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
	statement.setInt(6, cat.getId());
	statement.ExecuteUpdate();
	statement.close();

	@Override
	public void delete(int id) {

		PreparedStatement statement = connection.preparedStatement(delete);

		statement.setInt(1, id);
		statement.executeUpdate();
		statement.close();
		
	}

	@Override 
	public List<ModelCat> getAll() {
		List<ModelCat> list = null;

		try {
			list = new ArrayList<();
			Statement statement = Connection.createStatement();
			ResultSet rs = statement.executeQuery(select);
		
			while(rs.next()) {
					ModelCat cat = new ModelCat();

					cat.setId(rs.getInt("id"));
					cat.setNamaPemilik(rs.getString("nama_pemilik"));
					cat.setNamaKucing(rs.getString("nama_kucing"));
					cat.setNomerTelepon(rs.getInt("nomer_telepon"));
					cat.setLamaPenitipan(rs.getInt("lama_penitipan"));
					cat.setBiaya(rs.getInt("biaya"));

					list.add(cat);
				} 
			} catch (Exception e) {
				System.out.println(e.getMessage());
				} 
			return list;
		}

}
