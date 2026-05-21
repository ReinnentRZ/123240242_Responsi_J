/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Cat;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Lab Informatika
 */
public abstract class ModelTabel extends AbstractTableModel {

	List<ModelCat> daftarCat;
	
	String kolom[] = {
		"ID",
		"Nama Pemilik",
		"Nama Kucing",
		"Nomer Telepon",
		"Lama Penitipan",
		"Biaya",
	};
	
	public ModelTabel(List<ModelCat>daftarCat) {
		this.daftarCat = daftarCat;
	}
	
}
