class Deposito extends Rekening {
    private int jangkaWaktuBulan;
    private double sukuBunga;

    public Deposito(String nama, String no, double saldo, int jangka, double bunga) {
        super(nama, no, saldo);
        this.jangkaWaktuBulan = jangka;
        this.sukuBunga = bunga;
    }

    public void hitungBunga() {
        double bunga = (sukuBunga / 100) * saldo * jangkaWaktuBulan;
        saldo += bunga;
        System.out.println("Bunga Deposito: Rp" + bunga);
    }

    @Override
    public void tarik(double jumlah) {
        double denda = 0.1 * saldo;
        saldo -= (jumlah + denda);
        System.out.println("Tarik sebelum jatuh tempo! Denda 10%: Rp" + denda);
    }
}