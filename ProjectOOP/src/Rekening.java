public class Rekening {
    protected String namaPemilik;
    protected String nomorRekening;
    protected double saldo;

    public Rekening(String namaPemilik, String nomorRekening, double saldo) {
        this.namaPemilik = namaPemilik;
        this.nomorRekening = nomorRekening;
        this.saldo = saldo;
    }

    // Overloading Versi 1: Setor tunai biasa
    public void setor(double jumlah) {
        saldo += jumlah;
        System.out.println("Setor: Rp" + jumlah + " | Saldo sekarang: Rp" + saldo);
    }

    // Overloading Versi 2: Setor via transfer dengan biaya admin
    public void setor(double jumlah, boolean transfer) {
        if (transfer) {
            double biayaAdmin = 2500;
            saldo += (jumlah - biayaAdmin);
            System.out.println("Transfer masuk: Rp" + jumlah + " (Admin: Rp2500) | Saldo: Rp" + saldo);
        } else {
            setor(jumlah);
        }
    }

    public void tarik(double jumlah) {
        if (jumlah <= saldo) {
            saldo -= jumlah;
            System.out.println("Tarik: Rp" + jumlah + " | Sisa saldo: Rp" + saldo);
        } else {
            System.out.println("Saldo tidak mencukupi untuk tarik Rp" + jumlah);
        }
    }

    public void tampilkanInfo() {
        System.out.println("Pemilik: " + namaPemilik);
        System.out.println("No Rekening: " + nomorRekening);
        System.out.println("Saldo: Rp" + saldo);
    }
}