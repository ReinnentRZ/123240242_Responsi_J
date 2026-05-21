/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Cat.*;
import View.Cat.ViewData;
import java.util.List;
import javax.swing.JOptionPane;
/**
 *
 * @author Lab Informatika
 */
public class ControllerCat {
	ViewData view;
	InterfaceDAOCat daoCat;
	List<ModelCat> daftarCat;
	public ControllerCat(ViewData view) {
		this.view = view;
		daoCat = new DAOCat();
	}
	
	public void showAllCat() {
		daftarCat = daoBuku.getAll();
		ModelTable cat = new ModelTable(daftarCat);
		view.getTableCat().setModel(table);
	}
	
	public void insertCat() {
		try {
			ModelCat cat = new ModelCat();
			buku.setNamaPemilik(view.getNamaPemilik())
				
		}
	}
}
