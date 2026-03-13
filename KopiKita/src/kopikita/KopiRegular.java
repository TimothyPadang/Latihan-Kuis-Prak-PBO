/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kopikita;

/**
 *
 * @author timot
 */
public class KopiRegular extends PesananKopi {

    public KopiRegular(int hargaDasar, Pelanggan pelanggan) 
            throws DataPesananTidakValidException {
        super("Kopi Regular", hargaDasar, pelanggan);
    }

    @Override
    public int hitungTotalHarga() {
        return hargaDasar;
    }
}