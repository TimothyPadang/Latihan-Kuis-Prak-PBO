/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kopikita;

/**
 *
 * @author timot
 */
public class KopiSpesial extends PesananKopi implements Refill {

    public KopiSpesial(int hargaDasar, Pelanggan pelanggan) 
            throws DataPesananTidakValidException {
        super("Kopi Spesial", hargaDasar, pelanggan);
    }

    @Override
    public int hitungTotalHarga() {
        return hargaDasar + 10000;
    }

    @Override
    public void cetakInfoRefill() {
        System.out.println("Gratis Refill Sekali Kopikita");
    }
}
