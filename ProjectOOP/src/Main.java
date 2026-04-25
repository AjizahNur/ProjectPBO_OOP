import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Rekening> daftarRekening = new ArrayList<>();

        // Inisialisasi Objek
        Tabungan t1 = new Tabungan("Ziza", "T001", 5000000, 5.0);
        Giro g1 = new Giro("Nayo", "G001", 10000000, 2000000);
        Deposito d1 = new Deposito("Yaya", "D001", 20000000, 12, 7.5);

        daftarRekening.add(t1);
        daftarRekening.add(g1);
        daftarRekening.add(d1);

        // Simulasi Transaksi
        System.out.println("--- Simulasi Transaksi ---");
        t1.setor(1000000, true); // Overloading: transfer
        t1.hitungBunga(6);
        
        g1.tarik(11000000); // Melebihi saldo tapi dalam limit giro
        
        d1.tarik(5000000); // Penarikan deposito (kena denda)

        System.out.println("\n--- Daftar Semua Nasabah ---");
        Rekening tertinggi = daftarRekening.get(0);
        Rekening terendah = daftarRekening.get(0);

        for (Rekening r : daftarRekening) {
            r.tampilkanInfo();
            System.out.println("--------------------");
            
            if (r.saldo > tertinggi.saldo) tertinggi = r;
            if (r.saldo < terendah.saldo) terendah = r;
        }

        System.out.println("Saldo Tertinggi: " + tertinggi.namaPemilik + " (Rp" + tertinggi.saldo + ")");
        System.out.println("Saldo Terendah: " + terendah.namaPemilik + " (Rp" + terendah.saldo + ")");
    }
}