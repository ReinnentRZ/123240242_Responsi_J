/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Cat;

/**
 *
 * @author Lab Informatika
 */
public class ModelCat {
	private String namaPemilik, namaKucing;
	private Integer id, nomorTelepon, lamaPenitipan;
	double biaya;
	
	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public String getNamaPemilik() {
		return namaPemilik;
	}
	
	public void setNamaPemilik(String namaPemilik) {
		this.namaPemilik = namaPemilik;
	}
	
	public String getNamaKucing() {
		return namaKucing;
	}
	
	public void setNamaKucing(String namaKucing) {
		this.namaKucing = namaKucing;
	}
	
	public int getNomorTelepon() {
		return nomorTelepon;
	}
	
	public void setNomorTelepon(int nomorTelepon) {
		this.nomorTelepon = nomorTelepon;
	}
	
	public int getLamaPenitipan() {
		return lamaPenitipan;
	}
	
	public void setLamaPenitipan(int lamaPenitipan) {
		this.lamaPenitipan = lamaPenitipan;
	}
	
	public double getBiaya() {
		return biaya;
	}
	
	public void setBiaya(double biaya) {
		this.biaya = biaya;
	}
}
