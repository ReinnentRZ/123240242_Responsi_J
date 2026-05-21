/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Model.Cat;
import java.util.List;

/**
 *
 * @author Lab Informatika
 */
public interface InterfaceDAOCat {
	public void insert(ModelCat cat);
	public void update(ModelCat cat);
	public void delete(int id);
	public List<ModelCat> getAll();
}
