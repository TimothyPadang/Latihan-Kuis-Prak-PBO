/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kopikita;

/**
 *
 * @author timot
 */
public abstract class PesananKopi {
    protected String namaKopi;
    protected int hargaDasar;
    protected Pelanggan pelanggan;

    public PesananKopi(String namaKopi, int hargaDasar, Pelanggan pelanggan) 
            throws DataPesananTidakValidException {

        if (hargaDasar <= 0) {
            throw new DataPesananTidakValidException("Harga Dasar harus lebih dari 0!");
        }

        this.namaKopi = namaKopi;
        this.hargaDasar = hargaDasar;
        this.pelanggan = pelanggan;
    }
    
     public Pelanggan getPelanggan(){
        return pelanggan;
    }
    
    public abstract int hitungTotalHarga();

    public String getNamaKopi() {
        return namaKopi;
    }
}
