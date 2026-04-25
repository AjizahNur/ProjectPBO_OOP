class Tabungan extends Rekening {
    private double bungaTahunan;

    public Tabungan(String nama, String no, double saldo, double bunga) {
        super(nama, no, saldo);
        this.bungaTahunan = bunga;
    }

    public void hitungBunga(int bulan) {
        double bunga = (bungaTahunan / 100 / 12) * saldo * bulan;
        saldo += bunga;
        System.out.println("Bunga tabungan (" + bulan + " bln): Rp" + bunga);
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Bunga Tahunan: " + bungaTahunan + "%");
    }
}
